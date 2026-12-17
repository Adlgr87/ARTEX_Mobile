package com.honer.artexmobile;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class UiKt {
    private static final int C_BG = Color.parseColor("#0B1220");
    private static final int C_PANEL = Color.parseColor("#121A2B");
    private static final int C_PANEL2 = Color.parseColor("#1B2338");
    private static final int C_STROKE = Color.parseColor("#22304A");
    private static final int C_TEXT = Color.parseColor("#E6EDF7");
    private static final int C_MUTED = Color.parseColor("#8A9AB5");
    private static final int C_ACCENT = Color.parseColor("#22D3EE");
    private static final int C_GREEN = Color.parseColor("#34D399");
    private static final int C_RED = Color.parseColor("#F87171");
    private static final int C_YELLOW = Color.parseColor("#FBBF24");

    public static final int getC_BG() {
        return C_BG;
    }

    public static final int getC_PANEL() {
        return C_PANEL;
    }

    public static final int getC_PANEL2() {
        return C_PANEL2;
    }

    public static final int getC_STROKE() {
        return C_STROKE;
    }

    public static final int getC_TEXT() {
        return C_TEXT;
    }

    public static final int getC_MUTED() {
        return C_MUTED;
    }

    public static final int getC_ACCENT() {
        return C_ACCENT;
    }

    public static final int getC_GREEN() {
        return C_GREEN;
    }

    public static final int getC_RED() {
        return C_RED;
    }

    public static final int getC_YELLOW() {
        return C_YELLOW;
    }

    public static final int dp(Context ctx, int v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (int) (v * ctx.getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ GradientDrawable rr$default(int i, float f, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 20.0f;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        return rr(i, f, num);
    }

    public static final GradientDrawable rr(int color, float radius, Integer stroke) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(radius);
        g.setColor(color);
        if (stroke != null) {
            g.setStroke(2, stroke.intValue());
        }
        return g;
    }

    public static /* synthetic */ TextView tv$default(Context context, String str, float f, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 14.0f;
        }
        float f2 = f;
        if ((i2 & 4) != 0) {
            i = C_TEXT;
        }
        return tv(context, str, f2, i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
    }

    public static final TextView tv(Context context, String text, float f, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = new TextView(context);
        textView.setText(text);
        textView.setTextSize(f);
        textView.setTextColor(i);
        textView.setTypeface(z2 ? Typeface.MONOSPACE : Typeface.DEFAULT, z ? Typeface.BOLD : Typeface.NORMAL);
        textView.setLineSpacing(0.0f, 1.15f);
        return textView;
    }

    public static /* synthetic */ TextView chip$default(Context context, String str, int i, boolean z, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C_ACCENT;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        return chip(context, str, i, z, function0);
    }

    public static final TextView chip(Context $this$chip, String text, int color, boolean filled, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter($this$chip, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        TextView t = new TextView($this$chip);
        t.setText(text);
        t.setTextSize(13.0f);
        t.setTextColor(filled ? Color.parseColor("#06121B") : color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(android.view.Gravity.CENTER);
        t.setPadding(dp($this$chip, 14), dp($this$chip, 8), dp($this$chip, 14), dp($this$chip, 8));
        t.setBackground(rr(filled ? color : C_PANEL2, dp($this$chip, 14), filled ? null : Integer.valueOf(color)));
        if (function0 != null) {
            t.setClickable(true);
            t.setOnClickListener(new View.OnClickListener() {
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function0.invoke();
                }
            });
        }
        return t;
    }

    public static final TextView tab(Context $this$tab, String text, boolean selected, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter($this$tab, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView t = new TextView($this$tab);
        t.setText(text);
        t.setTextSize(12.5f);
        t.setTextColor(selected ? Color.parseColor("#06121B") : C_MUTED);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(android.view.Gravity.CENTER);
        t.setMaxLines(1);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setPadding(dp($this$tab, 4), dp($this$tab, 9), dp($this$tab, 4), dp($this$tab, 9));
        t.setBackground(rr(selected ? C_ACCENT : C_PANEL2, dp($this$tab, 12), selected ? null : Integer.valueOf(C_STROKE)));
        t.setClickable(true);
        t.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return t;
    }

    public static /* synthetic */ View bar$default(Context context, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C_GREEN;
        }
        return bar(context, f, i);
    }

    public static final View bar(Context $this$bar, float frac, int color) {
        Intrinsics.checkNotNullParameter($this$bar, "<this>");
        LinearLayout l = new LinearLayout($this$bar);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setBackground(rr$default(C_PANEL2, dp($this$bar, 5), null, 4, null));
        float f = RangesKt.coerceIn(frac, 0.0f, 1.0f);
        if (f > 0.001f) {
            View v = new View($this$bar);
            v.setBackgroundColor(color);
            l.addView(v, new LinearLayout.LayoutParams(0, dp($this$bar, 8), f));
        }
        float rest = 1.0f - f;
        if (rest > 0.001f) {
            l.addView(new View($this$bar), new LinearLayout.LayoutParams(0, dp($this$bar, 8), rest));
        }
        return l;
    }

    public static /* synthetic */ EditText edit$default(Context context, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return edit(context, str, str2, z, z2);
    }

    public static final EditText edit(Context $this$edit, String hint, String value, boolean mono, boolean multi) {
        Intrinsics.checkNotNullParameter($this$edit, "<this>");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(value, "value");
        EditText e = new EditText($this$edit);
        e.setHint(hint);
        e.setText(value);
        e.setTextSize(14.0f);
        e.setTextColor(C_TEXT);
        e.setHintTextColor(C_MUTED);
        e.setBackground(rr(C_PANEL2, dp($this$edit, 12), Integer.valueOf(Color.parseColor("#2B3752"))));
        e.setPadding(dp($this$edit, 12), dp($this$edit, 10), dp($this$edit, 12), dp($this$edit, 10));
        if (mono) {
            e.setTypeface(Typeface.MONOSPACE);
        }
        if (multi) {
            e.setInputType(131073);
            e.setMinLines(3);
            e.setGravity(48);
        } else {
            e.setInputType(1);
        }
        return e;
    }

    public static final LinearLayout box(Context $this$box) {
        Intrinsics.checkNotNullParameter($this$box, "<this>");
        LinearLayout l = new LinearLayout($this$box);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp($this$box, 16), dp($this$box, 14), dp($this$box, 16), dp($this$box, 14));
        l.setBackground(rr(C_PANEL, dp($this$box, 18), Integer.valueOf(C_STROKE)));
        return l;
    }

    public static final LinearLayout.LayoutParams lpTop(Context ctx, int top) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(ctx, top);
        return lp;
    }

    public static final LinearLayout.LayoutParams lpLeft(Context ctx, int left) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.leftMargin = dp(ctx, left);
        return lp;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final TextView statusChip(Context $this$statusChip, String st) {
        Intrinsics.checkNotNullParameter($this$statusChip, "<this>");
        Intrinsics.checkNotNullParameter(st, "st");
        switch (st.hashCode()) {
            case -1884319283:
                if (st.equals("stopped")) {
                    return chip$default($this$statusChip, "detenida", C_MUTED, false, null, 12, null);
                }
                break;
            case -934411963:
                if (st.equals("retest")) {
                    return chip$default($this$statusChip, "en retest", C_YELLOW, false, null, 12, null);
                }
                break;
            case -608496514:
                if (st.equals("rejected")) {
                    return chip$default($this$statusChip, "rechazado", C_RED, false, null, 12, null);
                }
                break;
            case -21437972:
                if (st.equals("blocked")) {
                    return chip$default($this$statusChip, "bloqueada", C_RED, false, null, 12, null);
                }
                break;
            case 108960:
                if (st.equals("new")) {
                    return chip$default($this$statusChip, "pendiente", C_ACCENT, false, null, 12, null);
                }
                break;
            case 3089282:
                if (st.equals("done")) {
                    return chip$default($this$statusChip, "terminada", C_GREEN, true, null, 8, null);
                }
                break;
            case 3227604:
                if (st.equals("idle")) {
                    return chip$default($this$statusChip, "inactiva", C_MUTED, false, null, 12, null);
                }
                break;
            case 3417674:
                if (st.equals("open")) {
                    return chip$default($this$statusChip, "abierto", C_YELLOW, false, null, 12, null);
                }
                break;
            case 97445748:
                if (st.equals("fixed")) {
                    return chip$default($this$statusChip, "corregido", C_GREEN, false, null, 12, null);
                }
                break;
            case 1185244855:
                if (st.equals("approved")) {
                    return chip$default($this$statusChip, "aprobado", C_GREEN, false, null, 12, null);
                }
                break;
            case 1442891765:
                if (st.equals("waiting_approval")) {
                    return chip$default($this$statusChip, "espera aprobación", C_YELLOW, true, null, 8, null);
                }
                break;
            case 1550783935:
                if (st.equals("running")) {
                    return chip$default($this$statusChip, "en curso", C_ACCENT, true, null, 8, null);
                }
                break;
        }
        return chip$default($this$statusChip, st, C_MUTED, false, null, 12, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int sevColor(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1078030475:
                if (lowerCase.equals("medium")) {
                    return C_YELLOW;
                }
                break;
            case 107348:
                if (lowerCase.equals("low")) {
                    return C_ACCENT;
                }
                break;
            case 3202466:
                if (lowerCase.equals("high")) {
                    return C_RED;
                }
                break;
            case 1952151455:
                if (lowerCase.equals("critical")) {
                    return Color.parseColor("#F472B6");
                }
                break;
        }
        return C_MUTED;
    }
}
