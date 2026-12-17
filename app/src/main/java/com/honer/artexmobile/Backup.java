package com.honer.artexmobile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.widget.Toast;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/**
 * F1/F3: copia de seguridad completa cifrada con contraseña (AES-256-GCM).
 * Necesaria para migrar los datos al cambiar de firma (el APK original está
 * firmado con una clave desconocida y hay que desinstalarlo).
 *
 * Formato v2: el JSON interno (BD + claves API) se cifra íntegro.
 * Una contraseña errónea falla siempre la autenticación GCM.
 *
 * Seguridad del ciclo de importación: todo el archivo importado se valida y
 * se prepara en un archivo temporal antes de tocar la base de datos actual; si
 * algo falla, la base de datos anterior se conserva y se restaura.
 */
public final class Backup {
    public static final int REQ_EXPORT = 9001;
    public static final int REQ_IMPORT = 9002;

    private static final String DB_NAME = "artex.db";
    private static final int KDF_ITER = 120000;
    private static final int FORMAT_VERSION = 2;
    private static final int MAX_FILE_BYTES = 128 * 1024 * 1024;

    private static String pendingPass = null;

    private Backup() {
    }

    public static void startExport(Activity act, String pass) {
        if (pass == null || pass.length() < 6) {
            toast(act, "Introduce una contraseña de al menos 6 caracteres");
            return;
        }
        pendingPass = pass;
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmm", Locale.US).format(new Date());
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("application/json");
        i.putExtra(Intent.EXTRA_TITLE, "artex-copia-" + stamp + ".artex.json");
        try {
            act.startActivityForResult(i, REQ_EXPORT);
        } catch (Exception e) {
            pendingPass = null;
            toast(act, "No se pudo abrir el selector de archivos: " + e.getMessage());
        }
    }

    public static void startImport(Activity act, String pass) {
        if (pass == null || pass.length() < 6) {
            toast(act, "Introduce una contraseña de al menos 6 caracteres");
            return;
        }
        pendingPass = pass;
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("*/*");
        try {
            act.startActivityForResult(i, REQ_IMPORT);
        } catch (Exception e) {
            pendingPass = null;
            toast(act, "No se pudo abrir el selector de archivos: " + e.getMessage());
        }
    }

    public static void onActivityResult(final Activity act, int requestCode, int resultCode, Intent data) {
        if (requestCode != REQ_EXPORT && requestCode != REQ_IMPORT) {
            return;
        }
        final String pass = pendingPass;
        pendingPass = null;
        if (pass == null || pass.length() < 6) {
            return;
        }
        if (resultCode != Activity.RESULT_OK || data == null || data.getData() == null) {
            return;
        }
        final Uri uri = data.getData();
        final boolean isExport = requestCode == REQ_EXPORT;
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (isExport) {
                        doExport(act, uri, pass);
                        toast(act, "Copia exportada correctamente");
                    } else {
                        doImport(act, uri, pass);
                        toast(act, "Copia importada. Reiniciando la app…");
                        restart(act);
                    }
                } catch (Exception e) {
                    String msg = e.getMessage();
                    if (msg == null || msg.length() == 0) {
                        msg = e.getClass().getSimpleName();
                    }
                    toast(act, (isExport ? "Error al exportar: " : "Error al importar: ") + msg);
                }
            }
        }, "artex-backup").start();
    }

    // ---------------------------------------------------------------- export

    private static void doExport(Context ctx, Uri uri, String pass) throws Exception {
        // Quiesce el motor para obtener un estado consistente y no exportar
        // tareas/intents a medio escribir.
        EngineService.INSTANCE.stop(ctx);
        Engine.INSTANCE.stop();

        Db.INSTANCE.checkpoint();
        File dbFile = ctx.getDatabasePath(DB_NAME);
        byte[] db = readAll(dbFile);
        checkSqlite(db, "La base de datos local no es válida");

        // Las claves se descifran aquí y vuelven a cifrarse con la contraseña
        // de la copia; al importar se re-cifran con el Keystore del dispositivo.
        JSONObject keys = new JSONObject();
        List<LlmProfile> profiles = Db.INSTANCE.profiles();
        for (LlmProfile p : profiles) {
            String plain = p.getApiKey() == null ? "" : p.getApiKey();
            keys.put(String.valueOf(p.getId()), plain);
        }

        JSONObject inner = new JSONObject();
        inner.put("db", Base64.encodeToString(db, Base64.NO_WRAP));
        inner.put("keys", keys);

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        SecretKey key = derive(pass, salt, KDF_ITER);
        String packed = encrypt(key, inner.toString().getBytes(StandardCharsets.UTF_8));

        JSONObject kdf = new JSONObject();
        kdf.put("alg", "PBKDF2WithHmacSHA1");
        kdf.put("iter", KDF_ITER);
        kdf.put("salt", Base64.encodeToString(salt, Base64.NO_WRAP));

        JSONObject root = new JSONObject();
        root.put("app", "ARTEX Mobile");
        root.put("v", FORMAT_VERSION);
        root.put("created", System.currentTimeMillis());
        root.put("kdf", kdf);
        root.put("data", packed);

        OutputStream os = ctx.getContentResolver().openOutputStream(uri, "wt");
        if (os == null) {
            throw new Exception("no se pudo abrir el archivo destino");
        }
        try {
            os.write(root.toString().getBytes(StandardCharsets.UTF_8));
            os.flush();
        } finally {
            os.close();
        }
    }

    // ---------------------------------------------------------------- import

    private static void doImport(Context ctx, Uri uri, String pass) throws Exception {
        // Bloquea la UI y quiesce el motor antes de tocar nada.
        Engine.INSTANCE.stop();
        EngineService.INSTANCE.stop(ctx);
        if (Engine.INSTANCE.getRunningTask() != -1L) {
            throw new Exception("detén la tarea en curso antes de importar una copia");
        }

        JSONObject root = new JSONObject(new String(readUri(ctx, uri), StandardCharsets.UTF_8));
        if (root.optInt("v", 0) != FORMAT_VERSION) {
            throw new Exception("versión de copia no soportada (se requiere v" + FORMAT_VERSION + ")");
        }
        JSONObject kdf = root.optJSONObject("kdf");
        if (kdf == null) {
            throw new Exception("copia sin datos de cifrado");
        }
        byte[] salt = Base64.decode(kdf.getString("salt"), Base64.NO_WRAP);
        int iter = kdf.optInt("iter", KDF_ITER);
        if (iter < 10000 || iter > 2000000) {
            throw new Exception("parámetros de cifrado no válidos");
        }
        SecretKey key = derive(pass, salt, iter);
        byte[] innerBytes;
        try {
            innerBytes = decrypt(key, root.getString("data"));
        } catch (Exception e) {
            throw new Exception("contraseña incorrecta o copia dañada");
        }

        JSONObject inner = new JSONObject(new String(innerBytes, StandardCharsets.UTF_8));
        byte[] db = Base64.decode(inner.getString("db"), Base64.NO_WRAP);
        checkSqlite(db, "La base de datos de la copia no es válida");

        // Valida la BD importada por completo antes de sustituir la actual.
        File tmpDb = prepareTmpDb(ctx, db);
        try {
            validateSqliteFile(tmpDb, "La base de datos de la copia está dañada");
        } catch (Exception e) {
            tmpDb.delete();
            throw e;
        }

        Map<Long, String> plainKeys = new LinkedHashMap<>();
        JSONObject keys = inner.optJSONObject("keys");
        if (keys != null) {
            Iterator<String> it = keys.keys();
            while (it.hasNext()) {
                String k = it.next();
                plainKeys.put(Long.valueOf(Long.parseLong(k)), keys.getString(k));
            }
        }

        File target = ctx.getDatabasePath(DB_NAME);
        File dir = target.getParentFile();
        if (dir != null && !dir.exists() && !dir.mkdirs()) {
            throw new Exception("no se pudo crear el directorio de datos");
        }

        // Conserva una copia de seguridad de la base de datos actual para rollback.
        File backupDb = new File(dir, DB_NAME + ".backup");
        copyFile(target, backupDb);
        boolean replaced = false;
        try {
            // Cierra la BD, sustituye el archivo y reabre con los datos importados.
            Db.INSTANCE.closeForImport();
            for (String suffix : new String[]{"-journal", "-wal", "-shm"}) {
                File extra = new File(dir, DB_NAME + suffix);
                if (extra.exists() && !extra.delete()) {
                    throw new Exception("no se pudo limpiar el journal de la base de datos");
                }
            }
            if (!tmpDb.renameTo(target)) {
                throw new Exception("no se pudo mover la copia a su sitio");
            }
            replaced = true;

            Db.INSTANCE.init(ctx);
            try {
                for (Map.Entry<Long, String> e : plainKeys.entrySet()) {
                    Db.INSTANCE.setProfileKey(e.getKey().longValue(),
                            Secure.INSTANCE.encrypt(e.getValue()));
                }
            } catch (Exception e) {
                // No persista claves en claro aunque el Keystore falle.
                throw new Exception("no se pudieron cifrar las claves LLM: " + e.getMessage());
            }
            Db.INSTANCE.recoverInterrupted();
        } catch (Exception e) {
            // Intenta restaurar la base de datos anterior antes de reportar el error.
            try {
                Db.INSTANCE.closeForImport();
                if (replaced && backupDb.exists()) {
                    if (!backupDb.renameTo(target)) {
                        copyFile(backupDb, target);
                    }
                }
                Db.INSTANCE.init(ctx);
            } catch (Exception ignored) {
            }
            throw e;
        } finally {
            backupDb.delete();
            tmpDb.delete();
        }
    }

    private static File prepareTmpDb(Context ctx, byte[] db) throws Exception {
        File dir = ctx.getCacheDir();
        if (dir == null || !dir.exists() && !dir.mkdirs()) {
            throw new Exception("no se pudo crear el directorio temporal");
        }
        File tmp = new File(dir, DB_NAME + ".import.tmp");
        FileOutputStream fos = new FileOutputStream(tmp);
        try {
            fos.write(db);
            fos.flush();
        } finally {
            fos.close();
        }
        return tmp;
    }

    private static void copyFile(File src, File dst) throws Exception {
        if (!src.exists()) {
            return;
        }
        InputStream in = new FileInputStream(src);
        try {
            OutputStream out = new FileOutputStream(dst);
            try {
                byte[] buf = new byte[16384];
                int n;
                while ((n = in.read(buf)) > 0) {
                    out.write(buf, 0, n);
                }
            } finally {
                out.close();
            }
        } finally {
            in.close();
        }
    }

    // --------------------------------------------------------------- helpers

    private static void restart(final Activity act) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                try {
                    Intent i = new Intent(act, MainActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    act.startActivity(i);
                    act.finishAffinity();
                } catch (Exception ignored) {
                }
            }
        });
    }

    private static void toast(final Activity act, final String msg) {
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(act, msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    private static byte[] readUri(Context ctx, Uri uri) throws Exception {
        InputStream is = ctx.getContentResolver().openInputStream(uri);
        if (is == null) {
            throw new Exception("no se pudo leer el archivo");
        }
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[16384];
            int total = 0;
            int n;
            while ((n = is.read(buf)) > 0) {
                total += n;
                if (total > MAX_FILE_BYTES) {
                    throw new Exception("el archivo es demasiado grande");
                }
                bos.write(buf, 0, n);
            }
            return bos.toByteArray();
        } finally {
            is.close();
        }
    }

    private static void checkSqlite(byte[] db, String message) throws Exception {
        if (db == null || db.length < 100) {
            throw new Exception(message);
        }
        String header = new String(db, 0, 15, StandardCharsets.US_ASCII);
        if (!"SQLite format 3".equals(header)) {
            throw new Exception(message);
        }
    }

    private static void validateSqliteFile(File f, String message) throws Exception {
        SQLiteDatabase db = null;
        try {
            db = SQLiteDatabase.openDatabase(f.getAbsolutePath(), null, SQLiteDatabase.OPEN_READONLY);
            android.database.Cursor c = db.rawQuery("PRAGMA integrity_check", null);
            try {
                if (!c.moveToFirst() || !"ok".equalsIgnoreCase(c.getString(0))) {
                    throw new Exception(message);
                }
            } finally {
                c.close();
            }
        } catch (Exception e) {
            throw new Exception(message);
        } finally {
            if (db != null) {
                db.close();
            }
        }
    }

    private static byte[] readAll(File f) throws Exception {
        FileInputStream in = new FileInputStream(f);
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream((int) f.length());
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            return bos.toByteArray();
        } finally {
            in.close();
        }
    }

    private static SecretKey derive(String pass, byte[] salt, int iter) throws Exception {
        SecretKeyFactory f = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
        PBEKeySpec spec = new PBEKeySpec(pass.toCharArray(), salt, iter, 256);
        try {
            return new SecretKeySpec(f.generateSecret(spec).getEncoded(), "AES");
        } finally {
            spec.clearPassword();
        }
    }

    /** Devuelve ivBase64:ciphertextBase64. GCM autentica también el IV. */
    private static String encrypt(SecretKey key, byte[] plain) throws Exception {
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
        byte[] ct = c.doFinal(plain);
        return Base64.encodeToString(iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(ct, Base64.NO_WRAP);
    }

    private static byte[] decrypt(SecretKey key, String packed) throws Exception {
        String[] parts = packed.split(":");
        if (parts.length != 2) {
            throw new Exception("bloque cifrado inválido");
        }
        byte[] iv = Base64.decode(parts[0], Base64.NO_WRAP);
        byte[] ct = Base64.decode(parts[1], Base64.NO_WRAP);
        Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
        c.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, iv));
        return c.doFinal(ct);
    }

    /** Diálogo de contraseña para exportar o importar una copia. */
    public static void showDialog(final Activity act, final boolean export) {
        android.widget.EditText pass = UiKt.edit$default(act, "Contraseña (mínimo 6 caracteres)", null, true, false, 10, null);
        pass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        android.widget.LinearLayout box = new android.widget.LinearLayout(act);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(UiKt.dp(act, 20), UiKt.dp(act, 14), UiKt.dp(act, 20), UiKt.dp(act, 14));
        box.addView(UiKt.tv$default(act, export ? "Exportar copia" : "Importar copia", 18.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        box.addView(UiKt.tv$default(act,
                export
                        ? "Se guarda un archivo con toda la app (BD, perfiles, evidencias). Todo el contenido se cifra con esta contraseña: sin ella la copia no se puede restaurar."
                        : "Selecciona el archivo exportado e introduce su contraseña. Los datos actuales se sustituyen por los de la copia.",
                12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(act, 6));
        box.addView(pass, UiKt.lpTop(act, 8));
        final AlertDialog d = new AlertDialog.Builder(act, R.style.ArtexDialog)
                .setView(box)
                .setPositiveButton(export ? "Exportar" : "Importar", null)
                .setNegativeButton("Cancelar", null)
                .create();
        final android.widget.EditText field = pass;
        d.setOnShowListener(new android.content.DialogInterface.OnShowListener() {
            @Override
            public void onShow(android.content.DialogInterface dialog) {
                d.getButton(android.content.DialogInterface.BUTTON_POSITIVE).setOnClickListener(new android.view.View.OnClickListener() {
                    @Override
                    public void onClick(android.view.View v) {
                        String s = field.getText().toString();
                        if (s.length() < 6) {
                            field.setError("Mínimo 6 caracteres");
                            return;
                        }
                        d.dismiss();
                        if (export) {
                            startExport(act, s);
                        } else {
                            startImport(act, s);
                        }
                    }
                });
            }
        });
        d.show();
    }
}
