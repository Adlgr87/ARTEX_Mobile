package com.honer.artexmobile;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class EngineService extends Service {
    private static final String CHANNEL_ID = "artex_engine";
    private static final int NOTIF_ID = 7;
    public static final Companion INSTANCE = new Companion(null);

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        // F0-fix: startForeground debe ocurrir siempre antes de que el motor pueda
        // detener el servicio (start + stop inmediato si no hay perfil LLM).
        startForegroundWith("Motor activo");
    }

    private void ensureChannel(NotificationManager nm) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel ch = new NotificationChannel(CHANNEL_ID, "Motor ARTEX", NotificationManager.IMPORTANCE_LOW);
            ch.setDescription("Estado de las tareas del motor local");
            ch.setShowBadge(false);
            nm.createNotificationChannel(ch);
        }
    }

    private Notification buildNotification(String text) {
        PendingIntent pi = PendingIntent.getActivity(this, 1,
                new android.content.Intent(this, (Class<?>) MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification n = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_artex)
                .setContentTitle("ARTEX Mobile")
                .setContentText(text)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setContentIntent(pi)
                .build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        return n;
    }

    private void startForegroundWith(String text) {
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        Intrinsics.checkNotNull(nm, "null cannot be cast to non-null type android.app.NotificationManager");
        ensureChannel(nm);
        Notification n = buildNotification(text);
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(NOTIF_ID, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        } else {
            startForeground(NOTIF_ID, n);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(android.content.Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int flags, int startId) {
        String text;
        if (intent == null || (text = intent.getStringExtra("text")) == null) {
            text = "Motor activo";
        }
        try {
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) {
                ensureChannel(nm);
                nm.notify(NOTIF_ID, buildNotification(text));
            }
        } catch (Exception ignored) {
        }
        return Service.START_STICKY;
    }

    /* compiled from: EngineService.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context ctx, String text) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(text, "text");
            try {
                android.content.Intent i = new android.content.Intent(ctx, (Class<?>) EngineService.class).putExtra("text", text);
                Intrinsics.checkNotNullExpressionValue(i, "putExtra(...)");
                ContextCompat.startForegroundService(ctx, i);
            } catch (Exception e) {
            }
        }

        public final void stop(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                ctx.stopService(new android.content.Intent(ctx, (Class<?>) EngineService.class));
            } catch (Exception e) {
            }
        }
    }
}
