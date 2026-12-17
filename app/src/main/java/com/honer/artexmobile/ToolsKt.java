package com.honer.artexmobile;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ToolsKt {
    public static final String shortText(String s, int n) {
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
