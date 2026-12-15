package com.honer.artexmobile;

import android.app.Notification;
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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EngineService.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/honer/artexmobile/EngineService;", "Landroid/app/Service;", "<init>", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EngineService extends Service {
    private static final String CHANNEL_ID = "artex_engine";
    private static final int NOTIF_ID = 7;

    /* renamed from: Companion, reason: from kotlin metadata */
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
            NotificationChannel ch = new NotificationChannel(CHANNEL_ID, "Motor ARTEX", 2);
            ch.setDescription("Estado de las tareas del motor local");
            ch.setShowBadge(false);
            nm.createNotificationChannel(ch);
        }
    }

    private Notification buildNotification(String text) {
        PendingIntent pi = PendingIntent.getActivity(this, 1,
                new android.content.Intent(this, (Class<?>) MainActivity.class), 201326592);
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
        NotificationManager nm = (NotificationManager) getSystemService("notification");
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
            NotificationManager nm = (NotificationManager) getSystemService("notification");
            if (nm != null) {
                ensureChannel(nm);
                nm.notify(NOTIF_ID, buildNotification(text));
            }
        } catch (Exception ignored) {
        }
        return 1;
    }

    /* compiled from: EngineService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/honer/artexmobile/EngineService$Companion;", "", "<init>", "()V", "start", "", "ctx", "Landroid/content/Context;", "text", "", "stop", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
