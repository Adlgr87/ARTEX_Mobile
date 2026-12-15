package com.honer.artexmobile;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: Priv.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000eJ*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fJ\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010$\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001a\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020 H\u0002J\u000e\u0010,\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/honer/artexmobile/Priv;", "", "<init>", "()V", "rootCache", "", "Ljava/lang/Boolean;", "rootAt", "", "rishCache", "rishAt", "statusCache", "", "modeFromSetting", "Lcom/honer/artexmobile/Priv$Mode;", "hasRoot", "hasTermux", "ctx", "Landroid/content/Context;", "hasShizuku", "hasRish", "force", "cachedStatus", "refreshStatus", "yn", "b", "resolve", "mode", "exec", "Lcom/honer/artexmobile/Priv$Res;", "cmd", "timeoutSec", "", "shq", "s", "root", "local", "runProc", "pb", "Ljava/lang/ProcessBuilder;", "readAll", "stream", "Ljava/io/InputStream;", "limit", "selfTest", "Mode", "Res", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Priv {
    private static volatile long rishAt;
    private static volatile Boolean rishCache;
    private static volatile long rootAt;
    private static volatile Boolean rootCache;
    public static final Priv INSTANCE = new Priv();
    private static volatile String statusCache = "comprobando…";

    /* compiled from: Priv.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/honer/artexmobile/Priv$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "ROOT", "SHIZUKU", "TERMUX", "LOCAL", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/honer/artexmobile/Priv$Res;", "", "code", "", "out", "", "backend", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getOut", "()Ljava/lang/String;", "getBackend", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        boolean r = false;
        try {
            Process p = new ProcessBuilder("su", "-c", "id").redirectErrorStream(true).start();
            InputStream inputStream = p.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it2 = bufferedReader;
                String out = TextStreamsKt.readText(it2);
                CloseableKt.closeFinally(bufferedReader, null);
                boolean done = p.waitFor(6L, TimeUnit.SECONDS);
                p.destroy();
                if (done && StringsKt.contains((CharSequence) out, (CharSequence) "uid=0", false)) {
                    r = true;
                }
            } finally {
            }
        } catch (Exception e) {
        }
        rootCache = Boolean.valueOf(r);
        rootAt = now;
        return r;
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
            Thread reader = new Thread(new Runnable() { // from class: com.honer.artexmobile.Priv$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Priv.runProc$lambda$3(sb, p);
                }
            });
            reader.start();
            boolean done = p.waitFor(timeoutSec, TimeUnit.SECONDS);
            if (!done) {
                p.destroyForcibly();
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

    /* JADX INFO: Access modifiers changed from: private */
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
