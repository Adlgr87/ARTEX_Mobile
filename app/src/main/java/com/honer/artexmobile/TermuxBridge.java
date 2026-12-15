package com.honer.artexmobile;

import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.honer.artexmobile.Priv;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TermuxBridge.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000fJ&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/honer/artexmobile/TermuxBridge;", "", "<init>", "()V", "callbacks", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/honer/artexmobile/TermuxBridge$Pending;", "seq", "Ljava/util/concurrent/atomic/AtomicInteger;", "run", "Lcom/honer/artexmobile/Priv$Res;", "ctx", "Landroid/content/Context;", "script", "", "timeoutSec", "backend", "deliver", "", "rid", "code", "out", NotificationCompat.CATEGORY_ERROR, "Pending", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TermuxBridge {
    public static final TermuxBridge INSTANCE = new TermuxBridge();
    private static final ConcurrentHashMap<Integer, Pending> callbacks = new ConcurrentHashMap<>();
    private static final AtomicInteger seq = new AtomicInteger(2000);

    private TermuxBridge() {
    }

    /* compiled from: TermuxBridge.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/honer/artexmobile/TermuxBridge$Pending;", "", "latch", "Ljava/util/concurrent/CountDownLatch;", "<init>", "(Ljava/util/concurrent/CountDownLatch;)V", "getLatch", "()Ljava/util/concurrent/CountDownLatch;", "code", "", "getCode", "()I", "setCode", "(I)V", "out", "", "getOut", "()Ljava/lang/String;", "setOut", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_ERROR, "getErr", "setErr", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Pending {
        private volatile int code;
        private volatile String err;
        private final CountDownLatch latch;
        private volatile String out;

        public Pending(CountDownLatch latch) {
            Intrinsics.checkNotNullParameter(latch, "latch");
            this.latch = latch;
            this.code = -1;
            this.out = "";
            this.err = "";
        }

        public final CountDownLatch getLatch() {
            return this.latch;
        }

        public final int getCode() {
            return this.code;
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final String getOut() {
            return this.out;
        }

        public final void setOut(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.out = str;
        }

        public final String getErr() {
            return this.err;
        }

        public final void setErr(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.err = str;
        }
    }

    public final Priv.Res run(Context ctx, String script, int timeoutSec, String backend) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(backend, "backend");
        int rid = seq.incrementAndGet();
        Pending p = new Pending(new CountDownLatch(1));
        callbacks.put(Integer.valueOf(rid), p);
        try {
            android.content.Intent i = new android.content.Intent();
            i.setClassName("com.termux", "com.termux.app.RunCommandService");
            i.setAction("com.termux.RUN_COMMAND");
            i.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
            i.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-c", script});
            i.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
            i.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
            i.putExtra("com.termux.RUN_COMMAND_SESSION_ACTION", "0");
            PendingIntent pi = PendingIntent.getBroadcast(ctx, rid, new android.content.Intent(ctx, (Class<?>) TermuxResultReceiver.class).putExtra("rid", rid), 167772160);
            i.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", pi);
            try {
                ctx.startService(i);
            } catch (Exception e) {
                try {
                    ctx.startForegroundService(i);
                } catch (Exception e2) {
                    callbacks.remove(Integer.valueOf(rid));
                    return new Priv.Res(-1, "Termux no acepta el comando: " + e2.getMessage() + ". ¿Termux instalado y allow-external-apps=true?", backend);
                }
            }
            boolean ok = p.getLatch().await(timeoutSec, TimeUnit.SECONDS);
            if (!ok) {
                callbacks.remove(Integer.valueOf(rid));
                return new Priv.Res(-125, "Termux no respondió en " + timeoutSec + "s (revisa allow-external-apps=true en ~/.termux/termux.properties y que Termux tenga sesión iniciada)", backend);
            }
            String txt = StringsKt.trim((CharSequence) (p.getOut() + (true ^ StringsKt.isBlank(p.getErr()) ? "\n--- stderr ---\n" + p.getErr() : ""))).toString();
            int code = p.getCode();
            String str = txt;
            if (StringsKt.isBlank(str)) {
                str = "(sin salida)";
            }
            return new Priv.Res(code, str, backend);
        } catch (Exception e3) {
            callbacks.remove(Integer.valueOf(rid));
            return new Priv.Res(-1, "Termux: " + e3.getMessage(), backend);
        }
    }

    public final void deliver(int rid, int code, String out, String err) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(err, "err");
        Pending p = callbacks.remove(Integer.valueOf(rid));
        if (p == null) {
            return;
        }
        p.setCode(code);
        p.setOut(out);
        p.setErr(err);
        p.getLatch().countDown();
    }
}
