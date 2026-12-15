package com.honer.artexmobile;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* compiled from: Db.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fJ\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fJ\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0015J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001bJ\u0006\u0010\"\u001a\u00020\u001bJ\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001bJ6\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010!\u001a\u00020\u001bJ\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00182\u0006\u00100\u001a\u00020\u000fH\u0002J\u0016\u00101\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u000fJ\u0016\u00103\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u00104\u001a\u00020*J\u0016\u00105\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u0015J\u000e\u00107\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001bJ0\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u000f2\b\b\u0002\u0010=\u001a\u00020\u000fJ\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00182\u0006\u00109\u001a\u00020\u001bJ\"\u0010@\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u000f2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010B\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001bJ\u0016\u0010C\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u000fJ\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00182\u0006\u00109\u001a\u00020\u001b2\b\b\u0002\u0010G\u001a\u00020\u0015J6\u0010H\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u001bJ+\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00182\u0006\u00100\u001a\u00020\u000f2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010OH\u0002¢\u0006\u0002\u0010PJ\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0\u00182\u0006\u00109\u001a\u00020\u001bJ\f\u0010R\u001a\b\u0012\u0004\u0012\u00020N0\u0018J\u0016\u0010S\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u000fJ\u001e\u0010T\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010U\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u000fJ\u0016\u0010W\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010V\u001a\u00020\u000fJ\u0014\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u00182\u0006\u00109\u001a\u00020\u001bJ.\u0010Z\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010[\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\u000fJ\u0010\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010!\u001a\u00020\u001bJ\u001e\u0010a\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010[\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020\u000fJ\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020d0\u00182\u0006\u00109\u001a\u00020\u001b2\b\b\u0002\u0010G\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006f"}, d2 = {"Lcom/honer/artexmobile/Db;", "", "<init>", "()V", "helper", "Lcom/honer/artexmobile/Db$Helper;", "db", "Landroid/database/sqlite/SQLiteDatabase;", "getDb", "()Landroid/database/sqlite/SQLiteDatabase;", "init", "", "ctx", "Landroid/content/Context;", "setting", "", "k", "def", "setSetting", "v", "setSettingInt", "", "settingInt", "profiles", "", "Lcom/honer/artexmobile/LlmProfile;", "addProfile", "", "name", "baseUrl", "apiKey", "model", "deleteProfile", "id", "activeProfileId", "setActiveProfile", "addTask", "goal", "scope", "budgetTokens", "budgetTurns", "gate", "", "rotate", "tasks", "Lcom/honer/artexmobile/Task;", "task", "queryTasks", "sql", "setTaskStatus", "st", "setTaskTurbo", DebugKt.DEBUG_PROPERTY_VALUE_ON, "addTokens", "n", "incTurns", "addIntent", "taskId", "title", "tool", "args", NotificationCompat.CATEGORY_STATUS, "intents", "Lcom/honer/artexmobile/Intent;", "setIntentStatus", "result", "resetRunning", "addFact", "text", "facts", "Lcom/honer/artexmobile/Fact;", "limit", "addFinding", "severity", "poe", "note", "evidenceId", "queryFindings", "Lcom/honer/artexmobile/Finding;", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", "findings", "allFindings", "setFindingStatus", "addAsset", "type", "value", "markAssetTested", "assets", "Lcom/honer/artexmobile/Asset;", "addEvidence", "kind", "ref", "request", "response", "evidence", "Lcom/honer/artexmobile/Evidence;", "addActivity", "message", "activity", "Lcom/honer/artexmobile/Act;", "Helper", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Db {
    public static final Db INSTANCE = new Db();
    private static Helper helper;

    private Db() {
    }

    private final SQLiteDatabase getDb() {
        Helper helper2 = helper;
        if (helper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("helper");
            helper2 = null;
        }
        SQLiteDatabase writableDatabase = helper2.getWritableDatabase();
        Intrinsics.checkNotNullExpressionValue(writableDatabase, "getWritableDatabase(...)");
        return writableDatabase;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (helper == null) {
            Context applicationContext = ctx.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            helper = new Helper(applicationContext);
        }
    }

    /* compiled from: Db.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/honer/artexmobile/Db$Helper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "c", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreate", "", "d", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "o", "", "n", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Helper extends SQLiteOpenHelper {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Helper(Context c) {
            super(c, "artex.db", (SQLiteDatabase.CursorFactory) null, 1);
            Intrinsics.checkNotNullParameter(c, "c");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase d) {
            Intrinsics.checkNotNullParameter(d, "d");
            d.execSQL("CREATE TABLE llm(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, base_url TEXT, api_key TEXT, model TEXT)");
            d.execSQL("CREATE TABLE tasks(id INTEGER PRIMARY KEY AUTOINCREMENT, goal TEXT, scope TEXT, status TEXT, turbo INTEGER DEFAULT 0, gate INTEGER DEFAULT 1, rotate INTEGER DEFAULT 0, budget_tokens INTEGER, budget_turns INTEGER, used_tokens INTEGER DEFAULT 0, used_turns INTEGER DEFAULT 0, created INTEGER)");
            d.execSQL("CREATE TABLE intents(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, title TEXT, tool TEXT, args TEXT, status TEXT, result TEXT, created INTEGER)");
            d.execSQL("CREATE TABLE facts(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, text TEXT, created INTEGER)");
            d.execSQL("CREATE TABLE findings(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, title TEXT, severity TEXT, poe TEXT, status TEXT, note TEXT, evidence_id INTEGER, created INTEGER)");
            d.execSQL("CREATE TABLE assets(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, type TEXT, value TEXT, tested INTEGER DEFAULT 0)");
            d.execSQL("CREATE TABLE evidence(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, kind TEXT, ref TEXT, request TEXT, response TEXT, ts INTEGER)");
            d.execSQL("CREATE TABLE activity(id INTEGER PRIMARY KEY AUTOINCREMENT, task_id INTEGER, kind TEXT, message TEXT, ts INTEGER)");
            d.execSQL("CREATE TABLE settings(k TEXT PRIMARY KEY, v TEXT)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase d, int o, int n) {
            Intrinsics.checkNotNullParameter(d, "d");
        }
    }

    public static /* synthetic */ String setting$default(Db db, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return db.setting(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r3 == null) goto L11;
     */
    public final synchronized String setting(String k, String def) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(def, "def");
        Cursor c = getDb().rawQuery("SELECT v FROM settings WHERE k=?", new String[]{k});
        try {
            if (c.moveToFirst() && !c.isNull(0)) {
                String v = c.getString(0);
                if (v != null) {
                    return v;
                }
            }
            return def;
        } finally {
            c.close();
        }
    }

    public final synchronized void setSetting(String k, String v) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ContentValues cv = new ContentValues();
        cv.put("k", k);
        cv.put("v", v);
        getDb().insertWithOnConflict("settings", null, cv, 5);
    }

    public final synchronized void setSettingInt(String k, int v) {
        Intrinsics.checkNotNullParameter(k, "k");
        setSetting(k, String.valueOf(v));
    }

    public final synchronized int settingInt(String k, int def) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(k, "k");
        intOrNull = StringsKt.toIntOrNull(setting(k, ""));
        return intOrNull != null ? intOrNull.intValue() : def;
    }

    public final synchronized List<LlmProfile> profiles() {
        ArrayList out = new ArrayList();
        Cursor c = getDb().rawQuery("SELECT id,name,base_url,api_key,model FROM llm ORDER BY id", null);
        try {
            while (c.moveToNext()) {
                long id = c.getLong(0);
                String name = c.getString(1);
                if (name == null) name = "";
                String base = c.getString(2);
                if (base == null) base = "";
                String key = c.getString(3);
                if (key == null) key = "";
                String decrypt = Secure.INSTANCE.decrypt(key);
                String model = c.getString(4);
                if (model == null) model = "";
                out.add(new LlmProfile(id, name, base, decrypt, model));
            }
        } finally {
            c.close();
        }
        return out;
    }

    public final synchronized long addProfile(String name, String baseUrl, String apiKey, String model) {
        ContentValues cv;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        cv = new ContentValues();
        cv.put("name", name);
        cv.put("base_url", baseUrl);
        cv.put("api_key", Secure.INSTANCE.encrypt(apiKey));
        cv.put("model", model);
        return getDb().insert("llm", null, cv);
    }

    public final synchronized void deleteProfile(long id) {
        getDb().delete("llm", "id=?", new String[]{String.valueOf(id)});
    }

    public final long activeProfileId() {
        return settingInt("active_profile", 0);
    }

    public final void setActiveProfile(long id) {
        setSettingInt("active_profile", (int) id);
    }

    public final synchronized long addTask(String goal, String scope, int budgetTokens, int budgetTurns, boolean gate, boolean rotate) {
        ContentValues cv;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(scope, "scope");
        cv = new ContentValues();
        cv.put("goal", goal);
        cv.put("scope", scope);
        cv.put(NotificationCompat.CATEGORY_STATUS, "idle");
        cv.put("turbo", (Integer) 0);
        cv.put("gate", Integer.valueOf(gate ? 1 : 0));
        cv.put("rotate", Integer.valueOf(rotate ? 1 : 0));
        cv.put("budget_tokens", Integer.valueOf(budgetTokens));
        cv.put("budget_turns", Integer.valueOf(budgetTurns));
        cv.put("created", Long.valueOf(System.currentTimeMillis()));
        return getDb().insert("tasks", null, cv);
    }

    public final synchronized List<Task> tasks() {
        return queryTasks("SELECT id,goal,scope,status,turbo,gate,rotate,budget_tokens,budget_turns,used_tokens,used_turns,created FROM tasks ORDER BY id DESC");
    }

    public final synchronized Task task(long id) {
        return (Task) CollectionsKt.firstOrNull((List) queryTasks("SELECT id,goal,scope,status,turbo,gate,rotate,budget_tokens,budget_turns,used_tokens,used_turns,created FROM tasks WHERE id=" + id));
    }

    private final List<Task> queryTasks(String sql) {
        ArrayList out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery(sql, null);
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                long j = c.getLong(0);
                String string = c.getString(1);
                String str = "";
                if (string == null) {
                    string = "";
                }
                String string2 = c.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = c.getString(3);
                if (string3 != null) {
                    str = string3;
                }
                out.add(new Task(j, string, string2, str, c.getInt(4) != 0, c.getInt(5) != 0, c.getInt(6) != 0, c.getInt(7), c.getInt(8), c.getInt(9), c.getInt(10), c.getLong(11)));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
            return out;
        } finally {
        }
    }

    public final synchronized void setTaskStatus(long id, String st) {
        Intrinsics.checkNotNullParameter(st, "st");
        getDb().execSQL("UPDATE tasks SET status=? WHERE id=?", new Object[]{st, Long.valueOf(id)});
    }

    public final synchronized void setTaskTurbo(long id, boolean on) {
        getDb().execSQL("UPDATE tasks SET turbo=? WHERE id=?", new Object[]{Integer.valueOf(on ? 1 : 0), Long.valueOf(id)});
    }

    public final synchronized void addTokens(long id, int n) {
        if (n > 0) {
            getDb().execSQL("UPDATE tasks SET used_tokens=used_tokens+? WHERE id=?", new Object[]{Integer.valueOf(n), Long.valueOf(id)});
        }
    }

    public final synchronized void incTurns(long id) {
        getDb().execSQL("UPDATE tasks SET used_turns=used_turns+1 WHERE id=?", new Object[]{Long.valueOf(id)});
    }

    public static /* synthetic */ long addIntent$default(Db db, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        String str5;
        if ((i & 16) == 0) {
            str5 = str4;
        } else {
            str5 = "new";
        }
        return db.addIntent(j, str, str2, str3, str5);
    }

    public final synchronized long addIntent(long taskId, String title, String tool, String args, String status) {
        ContentValues cv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(status, "status");
        cv = new ContentValues();
        cv.put("task_id", Long.valueOf(taskId));
        cv.put("title", title);
        cv.put("tool", tool);
        cv.put("args", args);
        cv.put(NotificationCompat.CATEGORY_STATUS, status);
        cv.put("result", "");
        cv.put("created", Long.valueOf(System.currentTimeMillis()));
        return getDb().insert("intents", null, cv);
    }

    public final synchronized List<Intent> intents(long taskId) {
        ArrayList out;
        Throwable th;
        out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery("SELECT id,task_id,title,tool,args,status,result,created FROM intents WHERE task_id=? ORDER BY id", new String[]{String.valueOf(taskId)});
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                try {
                    long j = c.getLong(0);
                    long j2 = c.getLong(1);
                    String string = c.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    String str = string;
                    String string2 = c.getString(3);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    String string3 = c.getString(4);
                    if (string3 == null) {
                        string3 = "";
                    }
                    String str3 = string3;
                    String string4 = c.getString(5);
                    if (string4 == null) {
                        string4 = "";
                    }
                    String str4 = string4;
                    String string5 = c.getString(6);
                    if (string5 == null) {
                        string5 = "";
                    }
                    out.add(new Intent(j, j2, str, str2, str3, str4, string5, c.getLong(7)));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(rawQuery, th);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
        } catch (Throwable th4) {
            th = th4;
        }
        return out;
    }

    public static /* synthetic */ void setIntentStatus$default(Db db, long j, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        db.setIntentStatus(j, str, str2);
    }

    public final synchronized void setIntentStatus(long id, String st, String result) {
        Intrinsics.checkNotNullParameter(st, "st");
        if (result == null) {
            getDb().execSQL("UPDATE intents SET status=? WHERE id=?", new Object[]{st, Long.valueOf(id)});
        } else {
            getDb().execSQL("UPDATE intents SET status=?, result=? WHERE id=?", new Object[]{st, result, Long.valueOf(id)});
        }
    }

    public final synchronized void resetRunning(long taskId) {
        getDb().execSQL("UPDATE intents SET status='approved' WHERE task_id=? AND status='running'", new Object[]{Long.valueOf(taskId)});
        getDb().execSQL("UPDATE intents SET status='new' WHERE task_id=? AND status='waiting_approval'", new Object[]{Long.valueOf(taskId)});
    }

    public final synchronized void addFact(long taskId, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ContentValues cv = new ContentValues();
        cv.put("task_id", Long.valueOf(taskId));
        cv.put("text", text);
        cv.put("created", Long.valueOf(System.currentTimeMillis()));
        getDb().insert("facts", null, cv);
    }

    public static /* synthetic */ List facts$default(Db db, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 200;
        }
        return db.facts(j, i);
    }

    public final synchronized List<Fact> facts(long taskId, int limit) {
        ArrayList out;
        Throwable th;
        out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery("SELECT id,task_id,text,created FROM facts WHERE task_id=? ORDER BY id DESC LIMIT ?", new String[]{String.valueOf(taskId), String.valueOf(limit)});
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                try {
                    long j = c.getLong(0);
                    long j2 = c.getLong(1);
                    String string = c.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    out.add(new Fact(j, j2, string, c.getLong(3)));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(rawQuery, th);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
            CollectionsKt.reverse(out);
        } catch (Throwable th4) {
            th = th4;
        }
        return out;
    }

    public final synchronized long addFinding(long taskId, String title, String severity, String poe, String note, long evidenceId) {
        ContentValues cv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(poe, "poe");
        Intrinsics.checkNotNullParameter(note, "note");
        cv = new ContentValues();
        cv.put("task_id", Long.valueOf(taskId));
        cv.put("title", title);
        cv.put("severity", severity);
        cv.put("poe", poe);
        cv.put(NotificationCompat.CATEGORY_STATUS, "open");
        cv.put("note", note);
        cv.put("evidence_id", Long.valueOf(evidenceId));
        cv.put("created", Long.valueOf(System.currentTimeMillis()));
        return getDb().insert("findings", null, cv);
    }

    private final List<Finding> queryFindings(String sql, String[] args) {
        ArrayList out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery(sql, args);
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                long j = c.getLong(0);
                long j2 = c.getLong(1);
                String string = c.getString(2);
                String str = string == null ? "" : string;
                String string2 = c.getString(3);
                String str2 = string2 == null ? "" : string2;
                String string3 = c.getString(4);
                String str3 = string3 == null ? "" : string3;
                String string4 = c.getString(5);
                String str4 = string4 == null ? "" : string4;
                String string5 = c.getString(6);
                out.add(new Finding(j, j2, str, str2, str3, str4, string5 == null ? "" : string5, c.getLong(7), c.getLong(8)));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
            return out;
        } finally {
        }
    }

    public final synchronized List<Finding> findings(long taskId) {
        return queryFindings("SELECT id,task_id,title,severity,poe,status,note,evidence_id,created FROM findings WHERE task_id=? ORDER BY id DESC", new String[]{String.valueOf(taskId)});
    }

    public final synchronized List<Finding> allFindings() {
        return queryFindings("SELECT id,task_id,title,severity,poe,status,note,evidence_id,created FROM findings ORDER BY id DESC LIMIT 300", null);
    }

    public final synchronized void setFindingStatus(long id, String st) {
        Intrinsics.checkNotNullParameter(st, "st");
        getDb().execSQL("UPDATE findings SET status=? WHERE id=?", new Object[]{st, Long.valueOf(id)});
    }

    public final synchronized void addAsset(long taskId, String type, String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        String v = StringsKt.trim((CharSequence) value).toString();
        if (v.length() == 0) {
            return;
        }
        Cursor rawQuery = getDb().rawQuery("SELECT id FROM assets WHERE task_id=? AND value=?", new String[]{String.valueOf(taskId), v});
        try {
            Cursor c = rawQuery;
            boolean exists = c.moveToFirst();
            CloseableKt.closeFinally(rawQuery, null);
            if (exists) {
                return;
            }
            ContentValues cv = new ContentValues();
            cv.put("task_id", Long.valueOf(taskId));
            cv.put("type", type);
            cv.put("value", v);
            cv.put("tested", (Integer) 0);
            getDb().insert("assets", null, cv);
        } finally {
        }
    }

    public final synchronized void markAssetTested(long taskId, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getDb().execSQL("UPDATE assets SET tested=1 WHERE task_id=? AND value=?", new Object[]{Long.valueOf(taskId), StringsKt.trim((CharSequence) value).toString()});
    }

    public final synchronized List<Asset> assets(long taskId) {
        ArrayList out;
        Throwable th;
        out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery("SELECT id,task_id,type,value,tested FROM assets WHERE task_id=? ORDER BY id", new String[]{String.valueOf(taskId)});
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                try {
                    long j = c.getLong(0);
                    long j2 = c.getLong(1);
                    String string = c.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    String str = string;
                    String string2 = c.getString(3);
                    if (string2 == null) {
                        string2 = "";
                    }
                    out.add(new Asset(j, j2, str, string2, c.getInt(4) != 0));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(rawQuery, th);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
        } catch (Throwable th4) {
            th = th4;
        }
        return out;
    }

    public final synchronized long addEvidence(long taskId, String kind, String ref, String request, String response) {
        ContentValues cv;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        cv = new ContentValues();
        cv.put("task_id", Long.valueOf(taskId));
        cv.put("kind", kind);
        cv.put("ref", ref);
        cv.put("request", StringsKt.take(request, 60000));
        cv.put("response", StringsKt.take(response, 60000));
        cv.put("ts", Long.valueOf(System.currentTimeMillis()));
        return getDb().insert("evidence", null, cv);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized Evidence evidence(long id) {
        Cursor rawQuery = getDb().rawQuery("SELECT id,task_id,kind,ref,request,response,ts FROM evidence WHERE id=?", new String[]{String.valueOf(id)});
        try {
            Cursor c = rawQuery;
            if (!c.moveToFirst()) {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
                return null;
            }
            long j = c.getLong(0);
            long j2 = c.getLong(1);
            String string = c.getString(2);
            if (string == null) {
                string = "";
            }
            String str = string;
            String string2 = c.getString(3);
            if (string2 == null) {
                string2 = "";
            }
            String str2 = string2;
            String string3 = c.getString(4);
            if (string3 == null) {
                string3 = "";
            }
            String str3 = string3;
            String string4 = c.getString(5);
            if (string4 == null) {
                string4 = "";
            }
            Evidence evidence = new Evidence(j, j2, str, str2, str3, string4, c.getLong(6));
            CloseableKt.closeFinally(rawQuery, null);
            return evidence;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(rawQuery, th);
                throw th2;
            }
        }
    }

    public final synchronized void addActivity(long taskId, String kind, String message) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        ContentValues cv = new ContentValues();
        cv.put("task_id", Long.valueOf(taskId));
        cv.put("kind", kind);
        cv.put("message", StringsKt.take(message, 2000));
        cv.put("ts", Long.valueOf(System.currentTimeMillis()));
        getDb().insert("activity", null, cv);
    }

    public static /* synthetic */ List activity$default(Db db, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 80;
        }
        return db.activity(j, i);
    }

    public final synchronized List<Act> activity(long taskId, int limit) {
        ArrayList out;
        Throwable th;
        out = new ArrayList();
        Cursor rawQuery = getDb().rawQuery("SELECT id,task_id,kind,message,ts FROM activity WHERE task_id=? ORDER BY id DESC LIMIT ?", new String[]{String.valueOf(taskId), String.valueOf(limit)});
        try {
            Cursor c = rawQuery;
            while (c.moveToNext()) {
                try {
                    long j = c.getLong(0);
                    long j2 = c.getLong(1);
                    String string = c.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    String str = string;
                    String string2 = c.getString(3);
                    if (string2 == null) {
                        string2 = "";
                    }
                    out.add(new Act(j, j2, str, string2, c.getLong(4)));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(rawQuery, th);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(rawQuery, null);
            CollectionsKt.reverse(out);
        } catch (Throwable th4) {
            th = th4;
        }
        return out;
    }
}
