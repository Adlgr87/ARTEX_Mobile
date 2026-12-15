package com.honer.artexmobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TermuxBridge.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/honer/artexmobile/TermuxResultReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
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
