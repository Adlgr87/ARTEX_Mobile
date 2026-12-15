package com.honer.artexmobile;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: App.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/honer/artexmobile/App;", "Landroid/app/Application;", "<init>", "()V", "onCreate", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class App extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Db.INSTANCE.init(this);
        if (Intrinsics.areEqual(Db.INSTANCE.setting("panel_url", ""), "http://127.0.0.1:8787") && Intrinsics.areEqual(Db.INSTANCE.setting("panel_url_fix", ""), "")) {
            Db.INSTANCE.setSetting("panel_url", "");
            Db.INSTANCE.setSetting("panel_url_fix", "1");
            Db.INSTANCE.setSetting("panel_mode", "local");
        }
    }
}
