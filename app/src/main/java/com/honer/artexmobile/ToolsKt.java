package com.honer.artexmobile;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Tools.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"short", "", "s", "n", "", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ToolsKt {
    /* renamed from: short, reason: not valid java name */
    public static final String m177short(String s, int n) {
        Intrinsics.checkNotNullParameter(s, "s");
        String t = StringsKt.trim((CharSequence) StringsKt.replace(s, "\n", " ", false)).toString();
        if (t.length() <= n) {
            return t;
        }
        String substring = t.substring(0, n);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring + "…";
    }
}
