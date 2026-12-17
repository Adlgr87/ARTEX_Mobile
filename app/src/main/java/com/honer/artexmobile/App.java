package com.honer.artexmobile;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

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
        // F3/F5: tras una muerte del proceso, ninguna tarea o intent debe quedar
        // marcada como en curso de forma huérfana.
        Db.INSTANCE.recoverInterrupted();
    }
}
