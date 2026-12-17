package com.honer.artexmobile;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

public final class Priv {
    private static volatile long rishAt;
    private static volatile Boolean rishCache;
    private static volatile long rootAt;
    private static volatile Boolean rootCache;
    public static final Priv INSTANCE = new Priv();
    private static volatile String statusCache = "comprobando…";

    /* compiled from: Priv.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Mode.SHIZUKU.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Mode.TERMUX.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: Priv.kt */
    public enum Mode {
        AUTO,
        ROOT,
        SHIZUKU,
        TERMUX,
        LOCAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    private Priv() {
    }

    /* compiled from: Priv.kt */
    public static final /* data */ class Res {
        private final String backend;
        private final int code;
        private final String out;

        public static /* synthetic */ Res copy$default(Res res, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = res.code;
            }
            if ((i2 & 2) != 0) {
                str = res.out;
            }
            if ((i2 & 4) != 0) {
                str2 = res.backend;
            }
            return res.copy(i, str, str2);
        }

        public final Res copy(int code, String out, String backend) {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(backend, "backend");
            return new Res(code, out, backend);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Res)) {
                return false;
            }
            Res res = (Res) other;
            return this.code == res.code && Intrinsics.areEqual(this.out, res.out) && Intrinsics.areEqual(this.backend, res.backend);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + this.out.hashCode()) * 31) + this.backend.hashCode();
        }

        public String toString() {
            return "Res(code=" + this.code + ", out=" + this.out + ", backend=" + this.backend + ")";
        }

        public Res(int code, String out, String backend) {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(backend, "backend");
            this.code = code;
            this.out = out;
            this.backend = backend;
        }

        public final String getBackend() {
            return this.backend;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getOut() {
            return this.out;
        }
    }

    public final Mode modeFromSetting() {
        try {
            return Mode.valueOf(Db.INSTANCE.setting("backend", "AUTO"));
        } catch (Exception e) {
            return Mode.AUTO;
        }
    }

    public final boolean hasRoot() {
        long now = System.currentTimeMillis();
        Boolean bool = rootCache;
        if (bool != null) {
            boolean it = bool.booleanValue();
            if (now - rootAt < 60000) {
                return it;
            }
        }
        Res r = runProc(new ProcessBuilder("su", "-c", "id"), 6);
        boolean ok = r.getCode() == 0 && StringsKt.contains((CharSequence) r.getOut(), (CharSequence) "uid=0", false);
        rootCache = Boolean.valueOf(ok);
        rootAt = now;
        return ok;
    }

    public final boolean hasTermux(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ctx.getPackageManager().getPackageInfo("com.termux", 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean hasShizuku(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ctx.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static /* synthetic */ boolean hasRish$default(Priv priv, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return priv.hasRish(context, z);
    }

    public final boolean hasRish(Context ctx, boolean force) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!hasTermux(ctx) || !hasShizuku(ctx)) {
            return false;
        }
        long now = System.currentTimeMillis();
        Boolean bool = rishCache;
        if (bool != null) {
            boolean it = bool.booleanValue();
            if (!force && now - rishAt < 120000) {
                return it;
            }
        }
        boolean r = StringsKt.contains((CharSequence) TermuxBridge.INSTANCE.run(ctx, "rish -c id", 12, "rish").getOut(), (CharSequence) "uid=", false);
        rishCache = Boolean.valueOf(r);
        rishAt = now;
        return r;
    }

    public final String cachedStatus() {
        return statusCache;
    }

    public final String refreshStatus(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean r = hasRoot();
        boolean t = hasTermux(ctx);
        boolean s = hasShizuku(ctx);
        statusCache = "root=" + yn(r) + " · Termux=" + yn(t) + " · Shizuku=" + yn(s);
        return statusCache;
    }

    private final String yn(boolean b) {
        return b ? "sí" : "no";
    }

    public final Mode resolve(Context ctx, Mode mode) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode != Mode.AUTO) {
            return mode;
        }
        if (hasRoot()) {
            return Mode.ROOT;
        }
        if (hasTermux(ctx)) {
            return (hasShizuku(ctx) && hasRish$default(this, ctx, false, 2, null)) ? Mode.SHIZUKU : Mode.TERMUX;
        }
        return Mode.LOCAL;
    }

    public static /* synthetic */ Res exec$default(Priv priv, Context context, String str, Mode mode, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            mode = Mode.AUTO;
        }
        if ((i2 & 8) != 0) {
            i = 60;
        }
        return priv.exec(context, str, mode, i);
    }

    public final Res exec(Context ctx, String cmd, Mode mode, int timeoutSec) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Mode b = resolve(ctx, mode);
        switch (WhenMappings.$EnumSwitchMapping$0[b.ordinal()]) {
            case 1:
                return root(cmd, timeoutSec);
            case 2:
                if (!hasTermux(ctx)) {
                    return new Res(-1, "Shizuku: falta Termux y el wrapper rish", "shizuku");
                }
                Res r = TermuxBridge.INSTANCE.run(ctx, "rish -c " + shq(cmd), timeoutSec + 15, "shizuku");
                if (r.getCode() == 0 || StringsKt.contains((CharSequence) r.getOut(), (CharSequence) "uid=", false)) {
                    return r;
                }
                rishCache = null;
                return new Res(r.getCode(), r.getOut() + "\n[¿Shizuku inactivo? Arranca Shizuku o cambia el backend a Termux/Root]", "shizuku");
            case 3:
                return hasTermux(ctx) ? TermuxBridge.INSTANCE.run(ctx, cmd, timeoutSec + 20, "termux") : new Res(-1, "Termux no está instalado", "termux");
            default:
                return local(cmd, timeoutSec);
        }
    }

    public final String shq(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return "'" + StringsKt.replace(s, "'", "'\\''", false) + "'";
    }

    private final Res root(String cmd, int timeoutSec) {
        Res r = runProc(new ProcessBuilder("su", "-c", cmd), timeoutSec);
        return new Res(r.getCode(), r.getOut(), "root");
    }

    public final Res local(String cmd, int timeoutSec) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Res r = runProc(new ProcessBuilder("sh", "-c", cmd), timeoutSec);
        return new Res(r.getCode(), r.getOut(), "local");
    }

    private final Res runProc(ProcessBuilder pb, int timeoutSec) {
        try {
            final Process p = pb.redirectErrorStream(true).start();
            final StringBuilder sb = new StringBuilder();
            Thread reader = new Thread(new Runnable() {
                @Override // java.lang.Runnable
                public final void run() {
                    Priv.runProc$lambda$3(sb, p);
                }
            });
            reader.start();
            boolean done = waitForExit(p, timeoutSec * 1000L);
            if (!done) {
                if (android.os.Build.VERSION.SDK_INT >= 26) {
                    p.destroyForcibly();
                } else {
                    p.destroy();
                }
                reader.join(800L);
                return new Res(-124, ((Object) sb) + "\n[timeout " + timeoutSec + "s]", "proc");
            }
            reader.join(1500L);
            int exitValue = p.exitValue();
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return new Res(exitValue, sb2, "proc");
        } catch (Exception e) {
            return new Res(-1, "exec: " + e.getMessage(), "proc");
        }
    }
    private static boolean waitForExit(Process process, long timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (true) {
            try {
                process.exitValue();
                return true;
            } catch (IllegalThreadStateException ignored) {
                // El proceso sigue vivo.
            }
            if (System.currentTimeMillis() >= deadline) {
                return false;
            }
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
    }

    public static final void runProc$lambda$3(StringBuilder $sb, Process $p) {
        Priv priv = INSTANCE;
        InputStream inputStream = $p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        $sb.append(readAll$default(priv, inputStream, 0, 2, null));
    }

    static /* synthetic */ String readAll$default(Priv priv, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 300000;
        }
        return priv.readAll(inputStream, i);
    }

    private final String readAll(InputStream stream, int limit) {
        StringBuilder sb = new StringBuilder();
        try {
            Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader br = bufferedReader;
                char[] buf = new char[4096];
                do {
                    int n = br.read(buf);
                    if (n <= 0) {
                        break;
                    }
                    sb.append(buf, 0, n);
                } while (sb.length() <= limit);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
            } finally {
            }
        } catch (Exception e) {
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final String selfTest(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        StringBuilder sb = new StringBuilder();
        boolean r = hasRoot();
        sb.append("root: ").append(r ? "OK (uid=0)" : "no disponible").append('\n');
        sb.append("Termux: ").append(hasTermux(ctx) ? "instalado" : "no instalado").append('\n');
        sb.append("Shizuku: ").append(hasShizuku(ctx) ? "instalado" : "no instalado").append('\n');
        sb.append("rish de Shizuku: ").append(hasRish(ctx, true) ? "OK" : "no responde").append('\n');
        Mode m = resolve(ctx, modeFromSetting());
        Res res = exec(ctx, "id; echo ---; uname -a", m, 25);
        sb.append("Backend elegido: ").append(m.name()).append(" · exit ").append(res.getCode()).append('\n');
        sb.append(StringsKt.take(res.getOut(), 700));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
