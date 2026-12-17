package com.honer.artexmobile;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.honer.artexmobile.Priv;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class TerminalScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private final Spinner backendSpinner;
    private boolean busy;
    private final EditText cmdEdit;
    private int histIdx;
    private final ArrayList<String> history;
    private final TextView out;
    private final TextView runChip;
    private final ScrollView scroll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0118, code lost:
    
        if (r12.equals("ROOT") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TerminalScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.out = UiKt.tv$default(this.act, "", 12.5f, UiKt.getC_GREEN(), false, true, 8, null);
        int i = 1;
        this.cmdEdit = UiKt.edit$default(this.act, "comando (sh)", null, true, false, 10, null);
        this.backendSpinner = new Spinner(this.act);
        this.scroll = new ScrollView(this.act);
        this.runChip = UiKt.chip(this.act, "▶ Ejecutar", UiKt.getC_GREEN(), true, new Function0() {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit runChip$lambda$0;
                runChip$lambda$0 = TerminalScreen.runChip$lambda$0(TerminalScreen.this);
                return runChip$lambda$0;
            }
        });
        this.history = new ArrayList<>();
        setOrientation(LinearLayout.VERTICAL);
        setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 6), UiKt.dp(this.act, 12), UiKt.dp(this.act, 8));
        LinearLayout top = new LinearLayout(this.act);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.addView(UiKt.tv$default(this.act, "Backend: ", 13.0f, UiKt.getC_MUTED(), false, false, 24, null));
        List modes = CollectionsKt.listOf((Object[]) new String[]{"Auto", "Root (su)", "Shizuku (rish)", "Termux", "Shell local"});
        this.backendSpinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this.act, android.R.layout.simple_spinner_dropdown_item, modes));
        Spinner spinner = this.backendSpinner;
        String str = Db.INSTANCE.setting("backend", "AUTO");
        switch (str.hashCode()) {
            case -1823876081:
                if (str.equals("TERMUX")) {
                    i = 3;
                    break;
                }
                i = 0;
                break;
            case -1515124615:
                if (str.equals("SHIZUKU")) {
                    i = 2;
                    break;
                }
                i = 0;
                break;
            case 2521314:
                break;
            case 72607563:
                if (str.equals("LOCAL")) {
                    i = 4;
                    break;
                }
                i = 0;
                break;
            default:
                i = 0;
                break;
        }
        spinner.setSelection(i);
        this.backendSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String str2;
                Db db = Db.INSTANCE;
                switch (position) {
                    case 1:
                        str2 = "ROOT";
                        break;
                    case 2:
                        str2 = "SHIZUKU";
                        break;
                    case 3:
                        str2 = "TERMUX";
                        break;
                    case 4:
                        str2 = "LOCAL";
                        break;
                    default:
                        str2 = "AUTO";
                        break;
                }
                db.setSetting("backend", str2);
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        top.addView(this.backendSpinner, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(top);
        EditText editText = this.cmdEdit;
        LinearLayout.LayoutParams $this$_init__u24lambda_u241 = new LinearLayout.LayoutParams(-1, -2);
        $this$_init__u24lambda_u241.topMargin = UiKt.dp(this.act, 6);
        Unit unit = Unit.INSTANCE;
        addView(editText, $this$_init__u24lambda_u241);
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, UiKt.dp(this.act, 6), 0, 0);
        row.addView(this.runChip);
        row.addView(UiKt.chip$default(this.act, "Limpiar", UiKt.getC_MUTED(), false, new Function0() {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _init_$lambda$2;
                _init_$lambda$2 = TerminalScreen._init_$lambda$2(TerminalScreen.this);
                return _init_$lambda$2;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        row.addView(UiKt.chip$default(this.act, "↑ Historial", UiKt.getC_ACCENT(), false, new Function0() {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _init_$lambda$3;
                _init_$lambda$3 = TerminalScreen._init_$lambda$3(TerminalScreen.this);
                return _init_$lambda$3;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        addView(row);
        this.scroll.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
        this.scroll.addView(this.out);
        addView(this.scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
    public static final Unit runChip$lambda$0(TerminalScreen this$0) {
        this$0.runCmd();
        return Unit.INSTANCE;
    }
    public static final Unit _init_$lambda$2(TerminalScreen this$0) {
        this$0.out.setText("");
        return Unit.INSTANCE;
    }
    public static final Unit _init_$lambda$3(TerminalScreen this$0) {
        if (!this$0.history.isEmpty()) {
            this$0.histIdx = (this$0.histIdx <= 0 ? this$0.history.size() : this$0.histIdx) - 1;
            this$0.cmdEdit.setText(this$0.history.get(this$0.histIdx));
            this$0.cmdEdit.setSelection(this$0.cmdEdit.getText().length());
        }
        return Unit.INSTANCE;
    }

    private final void append(String t) {
        this.out.append(t);
        this.scroll.post(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                TerminalScreen.append$lambda$4(TerminalScreen.this);
            }
        });
    }
    public static final void append$lambda$4(TerminalScreen this$0) {
        this$0.scroll.fullScroll(130);
    }

    private final void runCmd() {
        final Priv.Mode mode;
        if (this.busy) {
            return;
        }
        final String c = StringsKt.trim((CharSequence) this.cmdEdit.getText().toString()).toString();
        if (c.length() == 0) {
            return;
        }
        this.history.add(c);
        this.histIdx = this.history.size();
        switch (this.backendSpinner.getSelectedItemPosition()) {
            case 1:
                mode = Priv.Mode.ROOT;
                break;
            case 2:
                mode = Priv.Mode.SHIZUKU;
                break;
            case 3:
                mode = Priv.Mode.TERMUX;
                break;
            case 4:
                mode = Priv.Mode.LOCAL;
                break;
            default:
                mode = Priv.Mode.AUTO;
                break;
        }
        this.busy = true;
        this.runChip.setAlpha(0.45f);
        this.runChip.setText("⏳ Ejecutando…");
        append("\n$ " + c + "\n");
        final Context app = this.act.getApplicationContext();
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                TerminalScreen.runCmd$lambda$6(app, c, mode, TerminalScreen.this);
            }
        }).start();
    }
    public static final void runCmd$lambda$6(Context $app, String $c, Priv.Mode $mode, final TerminalScreen this$0) {
        Priv priv = Priv.INSTANCE;
        Intrinsics.checkNotNull($app);
        final Priv.Res r = priv.exec($app, $c, $mode, 90);
        this$0.act.runOnUiThread(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                TerminalScreen.runCmd$lambda$6$lambda$5(r, this$0);
            }
        });
    }
    public static final void runCmd$lambda$6$lambda$5(Priv.Res $r, TerminalScreen this$0) {
        String tail;
        if ($r.getOut().length() > 20000) {
            tail = StringsKt.take($r.getOut(), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH) + "\n…[salida recortada]";
        } else {
            tail = $r.getOut();
        }
        this$0.append("[" + $r.getBackend() + " exit " + $r.getCode() + "]\n" + tail + "\n");
        this$0.busy = false;
        this$0.runChip.setAlpha(1.0f);
        this$0.runChip.setText("▶ Ejecutar");
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
    }
}
