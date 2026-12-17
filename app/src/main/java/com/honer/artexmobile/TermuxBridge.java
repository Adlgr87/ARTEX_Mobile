package com.honer.artexmobile;

import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.honer.artexmobile.Priv;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class TermuxBridge {
    public static final TermuxBridge INSTANCE = new TermuxBridge();
    private static final ConcurrentHashMap<Integer, Pending> callbacks = new ConcurrentHashMap<>();
    private static final AtomicInteger seq = new AtomicInteger(2000);

    private TermuxBridge() {
    }

    /* compiled from: TermuxBridge.kt */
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
            PendingIntent pi = PendingIntent.getBroadcast(ctx, rid, new android.content.Intent(ctx, (Class<?>) TermuxResultReceiver.class).putExtra("rid", rid), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE);
            i.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", pi);
            try {
                ctx.startService(i);
            } catch (Exception e) {
                callbacks.remove(Integer.valueOf(rid));
                return new Priv.Res(-1, "Termux no aceptó el comando en segundo plano: " + e.getMessage() + ". Abre Termux y vuelve a intentarlo.", backend);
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
