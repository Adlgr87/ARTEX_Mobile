package com.honer.artexmobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

public final class TermuxResultReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, android.content.Intent intent) {
        String out;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int code = -1;
        int rid = intent.getIntExtra("rid", -1);
        if (rid < 0) {
            return;
        }
        Bundle b = intent.getBundleExtra("result");
        if (b == null) {
            b = intent.getExtras();
        }
        String err = "";
        if (b == null || (out = b.getString("stdout")) == null) {
            out = "";
        }
        if ((b != null && (string = b.getString("stderr")) != null) || (b != null && (string = b.getString("errmsg")) != null)) {
            err = string;
        }
        if (b != null) {
            Bundle it = b;
            code = it.getInt(it.containsKey("exit_code") ? "exit_code" : "exitCode", -1);
        }
        TermuxBridge.INSTANCE.deliver(rid, code, out, err);
    }
}
