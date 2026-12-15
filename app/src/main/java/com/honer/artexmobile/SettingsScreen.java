package com.honer.artexmobile;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.honer.artexmobile.Net;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/honer/artexmobile/SettingsScreen;", "Landroid/widget/LinearLayout;", "Lcom/honer/artexmobile/Refreshable;", "act", "Lcom/honer/artexmobile/MainActivity;", "<init>", "(Lcom/honer/artexmobile/MainActivity;)V", "scroll", "Landroid/widget/ScrollView;", "wrap", "statusTv", "Landroid/widget/TextView;", "refresh", "", "refreshStatusAsync", "render", "guideText", "", "profileDialog", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SettingsScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private final ScrollView scroll;
    private final TextView statusTv;
    private final LinearLayout wrap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.scroll = new ScrollView(this.act);
        this.wrap = new LinearLayout(this.act);
        this.statusTv = UiKt.tv$default(this.act, "", 12.0f, UiKt.getC_MUTED(), false, false, 24, null);
        setOrientation(1);
        this.wrap.setOrientation(1);
        this.wrap.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 8), UiKt.dp(this.act, 12), UiKt.dp(this.act, 30));
        this.scroll.addView(this.wrap);
        addView(this.scroll, new LinearLayout.LayoutParams(-1, -1));
        render();
        refreshStatusAsync();
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
    }

    private final void refreshStatusAsync() {
        this.statusTv.setText("Estado: " + Priv.INSTANCE.cachedStatus());
        new Thread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                SettingsScreen.refreshStatusAsync$lambda$1(SettingsScreen.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshStatusAsync$lambda$1(final SettingsScreen this$0) {
        Priv priv = Priv.INSTANCE;
        Context applicationContext = this$0.act.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String s = "Estado: " + priv.refreshStatus(applicationContext);
        this$0.act.runOnUiThread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                SettingsScreen.refreshStatusAsync$lambda$1$lambda$0(this$0, s);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshStatusAsync$lambda$1$lambda$0(SettingsScreen this$0, String $s) {
        this$0.statusTv.setText($s);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void render() {
        int cur;
        this.wrap.removeAllViews();
        this.wrap.addView(UiKt.tv$default(this.act, "Ajustes", 18.0f, UiKt.getC_TEXT(), true, false, 16, null));
        this.statusTv.setText("Estado: " + Priv.INSTANCE.cachedStatus());
        this.wrap.addView(this.statusTv, UiKt.lpTop(this.act, 6));
        this.wrap.addView(UiKt.tv$default(this.act, "LLM (compatible OpenAI)", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        final List profiles = Db.INSTANCE.profiles();
        if (profiles.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "Sin perfiles. Añade uno: OpenAI, OpenRouter, relay compatible u Ollama en http://IP:11434/v1", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        }
        final long activeId = Db.INSTANCE.activeProfileId();
        Iterator<LlmProfile> it = profiles.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final LlmProfile p = it.next();
            LinearLayout b = UiKt.box(this.act);
            b.addView(UiKt.tv$default(this.act, p.getName() + (p.getId() == activeId ? " · ACTIVO" : ""), 14.0f, p.getId() == activeId ? UiKt.getC_GREEN() : UiKt.getC_TEXT(), true, false, 16, null));
            b.addView(UiKt.tv$default(this.act, p.getModel() + " @ " + ToolsKt.m177short(p.getBaseUrl(), 50), 12.0f, UiKt.getC_MUTED(), false, true, 8, null), UiKt.lpTop(this.act, 4));
            LinearLayout row = new LinearLayout(this.act);
            row.setOrientation(0);
            row.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
            row.addView(UiKt.chip$default(this.act, "Activar", UiKt.getC_ACCENT(), false, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit render$lambda$2;
                    render$lambda$2 = SettingsScreen.render$lambda$2(p, SettingsScreen.this);
                    return render$lambda$2;
                }
            }, 4, null));
            row.addView(UiKt.chip$default(this.act, "Borrar", UiKt.getC_RED(), false, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit render$lambda$4;
                    render$lambda$4 = SettingsScreen.render$lambda$4(p, activeId, profiles, SettingsScreen.this);
                    return render$lambda$4;
                }
            }, 4, null), UiKt.lpLeft(this.act, 8));
            b.addView(row);
            this.wrap.addView(b, UiKt.lpTop(this.act, 8));
        }
        this.wrap.addView(UiKt.chip(this.act, "+ Perfil LLM", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$5;
                render$lambda$5 = SettingsScreen.render$lambda$5(SettingsScreen.this);
                return render$lambda$5;
            }
        }), UiKt.lpTop(this.act, 10));
        this.wrap.addView(UiKt.tv$default(this.act, "Ejecución de comandos", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 18));
        List modes = CollectionsKt.listOf((Object[]) new String[]{"Auto (root > Shizuku > Termux > local)", "Root (su)", "Shizuku (rish)", "Termux", "Shell local"});
        String str = Db.INSTANCE.setting("backend", "AUTO");
        switch (str.hashCode()) {
            case -1823876081:
                if (str.equals("TERMUX")) {
                    cur = 3;
                    break;
                }
                cur = 0;
                break;
            case -1515124615:
                if (str.equals("SHIZUKU")) {
                    cur = 2;
                    break;
                }
                cur = 0;
                break;
            case 2521314:
                if (str.equals("ROOT")) {
                    cur = 1;
                    break;
                }
                cur = 0;
                break;
            case 72607563:
                if (str.equals("LOCAL")) {
                    cur = 4;
                    break;
                }
                cur = 0;
                break;
            default:
                cur = 0;
                break;
        }
        Spinner sp = new Spinner(this.act);
        sp.setAdapter((SpinnerAdapter) new ArrayAdapter(this.act, android.R.layout.simple_spinner_dropdown_item, modes));
        sp.setSelection(cur);
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.honer.artexmobile.SettingsScreen$render$4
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
        this.wrap.addView(sp, UiKt.lpTop(this.act, 6));
        this.wrap.addView(UiKt.tv$default(this.act, guideText(), 11.5f, UiKt.getC_MUTED(), false, true, 8, null), UiKt.lpTop(this.act, 8));
        final TextView diagTv = UiKt.tv$default(this.act, "", 11.5f, UiKt.getC_TEXT(), false, true, 8, null);
        this.wrap.addView(UiKt.chip(this.act, "Probar ejecución de comandos", UiKt.getC_YELLOW(), true, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$8;
                render$lambda$8 = SettingsScreen.render$lambda$8(diagTv, SettingsScreen.this);
                return render$lambda$8;
            }
        }), UiKt.lpTop(this.act, 8));
        this.wrap.addView(diagTv, UiKt.lpTop(this.act, 6));
        this.wrap.addView(UiKt.tv$default(this.act, "Presupuesto y ruido", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 18));
        final EditText bt = UiKt.edit$default(this.act, "Tokens por tarea (300000)", String.valueOf(Db.INSTANCE.settingInt("budget_tokens", 300000)), false, false, 12, null);
        final EditText btu = UiKt.edit$default(this.act, "Turnos por tarea (40)", String.valueOf(Db.INSTANCE.settingInt("budget_turns", 40)), false, false, 12, null);
        this.wrap.addView(bt, UiKt.lpTop(this.act, 6));
        this.wrap.addView(btu, UiKt.lpTop(this.act, 6));
        List noises = CollectionsKt.listOf((Object[]) new String[]{"quiet (1 req/s)", "balanced (5 req/s)", "aggressive (20 req/s)"});
        String str2 = Db.INSTANCE.setting("noise", "balanced");
        int curN = Intrinsics.areEqual(str2, "quiet") ? 0 : Intrinsics.areEqual(str2, "aggressive") ? 2 : 1;
        Spinner spN = new Spinner(this.act);
        spN.setAdapter((SpinnerAdapter) new ArrayAdapter(this.act, android.R.layout.simple_spinner_dropdown_item, noises));
        spN.setSelection(curN);
        spN.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.honer.artexmobile.SettingsScreen$render$6
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String str3;
                Db db = Db.INSTANCE;
                switch (position) {
                    case 0:
                        str3 = "quiet";
                        break;
                    case 1:
                    default:
                        str3 = "balanced";
                        break;
                    case 2:
                        str3 = "aggressive";
                        break;
                }
                db.setSetting("noise", str3);
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        this.wrap.addView(spN, UiKt.lpTop(this.act, 6));
        this.wrap.addView(UiKt.chip(this.act, "Guardar presupuesto", UiKt.getC_GREEN(), true, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$9;
                render$lambda$9 = SettingsScreen.render$lambda$9(bt, btu, SettingsScreen.this);
                return render$lambda$9;
            }
        }), UiKt.lpTop(this.act, 8));
        this.wrap.addView(UiKt.tv$default(this.act, "Auto-aprobar comandos (regex por línea)", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 18));
        final EditText al = UiKt.edit(this.act, "p. ej. ^nmap", Db.INSTANCE.setting("allowlist", ""), true, true);
        this.wrap.addView(al, UiKt.lpTop(this.act, 6));
        this.wrap.addView(UiKt.tv$default(this.act, "Si un comando coincide con alguna regex, no pide aprobación manual (el scope se aplica siempre).", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        this.wrap.addView(UiKt.chip(this.act, "Guardar allowlist", UiKt.getC_GREEN(), true, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$10;
                render$lambda$10 = SettingsScreen.render$lambda$10(al, SettingsScreen.this);
                return render$lambda$10;
            }
        }), UiKt.lpTop(this.act, 8));
        this.wrap.addView(UiKt.tv$default(this.act, "Panel web ARTEX (servidor remoto)", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 18));
        final EditText panelUrl = UiKt.edit$default(this.act, "http://192.168.1.20:8787", Db.INSTANCE.setting("panel_url", ""), true, false, 8, null);
        this.wrap.addView(panelUrl, UiKt.lpTop(this.act, 6));
        LinearLayout prow = new LinearLayout(this.act);
        prow.setOrientation(0);
        prow.addView(UiKt.chip(this.act, "Guardar URL", UiKt.getC_GREEN(), true, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$11;
                render$lambda$11 = SettingsScreen.render$lambda$11(panelUrl, SettingsScreen.this);
                return render$lambda$11;
            }
        }));
        prow.addView(UiKt.chip$default(this.act, "Probar conexión", UiKt.getC_ACCENT(), false, new Function0() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit render$lambda$14;
                render$lambda$14 = SettingsScreen.render$lambda$14(panelUrl, SettingsScreen.this);
                return render$lambda$14;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        this.wrap.addView(prow, UiKt.lpTop(this.act, 8));
        this.wrap.addView(UiKt.tv$default(this.act, "La pestaña Panel (modo local) muestra el dashboard nativo; Panel web abre esta dirección en un WebView. En el teléfono no hay servidor ARTEX: ejecútalo en tu PC o VPS (Go + PostgreSQL + Docker) y usa su IP en la misma red o una VPN.", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$2(LlmProfile $p, SettingsScreen this$0) {
        Db.INSTANCE.setActiveProfile($p.getId());
        this$0.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$4(LlmProfile $p, long $activeId, List $profiles, SettingsScreen this$0) {
        Object element$iv;
        Db.INSTANCE.deleteProfile($p.getId());
        if ($activeId == $p.getId()) {
            Db db = Db.INSTANCE;
            List $this$firstOrNull$iv = $profiles;
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    element$iv = it.next();
                    LlmProfile it2 = (LlmProfile) element$iv;
                    if (it2.getId() != $p.getId()) {
                        break;
                    }
                } else {
                    element$iv = null;
                    break;
                }
            }
            LlmProfile llmProfile = (LlmProfile) element$iv;
            db.setActiveProfile(llmProfile != null ? llmProfile.getId() : 0L);
        }
        this$0.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$5(SettingsScreen this$0) {
        this$0.profileDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$8(final TextView $diagTv, final SettingsScreen this$0) {
        $diagTv.setText("Probando… (puede tardar unos segundos)");
        new Thread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SettingsScreen.render$lambda$8$lambda$7(this$0, $diagTv);
            }
        }).start();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$8$lambda$7(final SettingsScreen this$0, final TextView $diagTv) {
        Priv priv = Priv.INSTANCE;
        Context applicationContext = this$0.act.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String t = priv.selfTest(applicationContext);
        this$0.act.runOnUiThread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                SettingsScreen.render$lambda$8$lambda$7$lambda$6($diagTv, t, this$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$8$lambda$7$lambda$6(TextView $diagTv, String $t, SettingsScreen this$0) {
        $diagTv.setText($t);
        this$0.refreshStatusAsync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$9(EditText $bt, EditText $btu, SettingsScreen this$0) {
        Db db = Db.INSTANCE;
        Integer intOrNull = StringsKt.toIntOrNull($bt.getText().toString());
        db.setSettingInt("budget_tokens", intOrNull != null ? intOrNull.intValue() : 300000);
        Db db2 = Db.INSTANCE;
        Integer intOrNull2 = StringsKt.toIntOrNull($btu.getText().toString());
        db2.setSettingInt("budget_turns", intOrNull2 != null ? intOrNull2.intValue() : 40);
        Toast.makeText(this$0.act, "Presupuesto guardado", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$10(EditText $al, SettingsScreen this$0) {
        Db.INSTANCE.setSetting("allowlist", $al.getText().toString());
        Toast.makeText(this$0.act, "Allowlist guardada", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$11(EditText $panelUrl, SettingsScreen this$0) {
        String u = Net.INSTANCE.normalize($panelUrl.getText().toString());
        Db.INSTANCE.setSetting("panel_url", u);
        $panelUrl.setText(u);
        Toast.makeText(this$0.act, u.length() == 0 ? "URL borrada" : "URL guardada", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$14(EditText $panelUrl, final SettingsScreen this$0) {
        final String u = Net.INSTANCE.normalize($panelUrl.getText().toString());
        if (u.length() == 0) {
            Toast.makeText(this$0.act, "Escribe una URL primero", 0).show();
        } else {
            new Thread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsScreen.render$lambda$14$lambda$13(u, this$0);
                }
            }).start();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$14$lambda$13(String $u, final SettingsScreen this$0) {
        final Net.Probe r = Net.probe$default(Net.INSTANCE, $u, 0, 2, null);
        this$0.act.runOnUiThread(new Runnable() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SettingsScreen.render$lambda$14$lambda$13$lambda$12(this$0, r);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$14$lambda$13$lambda$12(SettingsScreen this$0, Net.Probe $r) {
        String detail;
        StringBuilder sb;
        String str;
        MainActivity mainActivity = this$0.act;
        if ($r.getOk()) {
            detail = $r.getDetail();
            sb = new StringBuilder();
            str = "Conectado · ";
        } else {
            detail = $r.getDetail();
            sb = new StringBuilder();
            str = "Sin conexión · ";
        }
        Toast.makeText(mainActivity, sb.append(str).append(detail).toString(), 1).show();
    }

    private final String guideText() {
        return "CÓMO HABILITAR COMANDOS\n\n1) ROOT (recomendado para pentest)\n   Instala Magisk o KernelSU. La app ejecuta: su -c \"...\"\n\n2) SHIZUKU (sin root, con ADB)\n   - Instala Shizuku y arráncalo por depuración inalámbrica.\n   - Instala Termux; dentro ejecuta:\n       cp /sdcard/Download/rish $PREFIX/bin/rish\n       chmod +x $PREFIX/bin/rish\n     (rish se exporta desde la app Shizuku: Use Shizuku in terminal apps)\n   - En Termux crea ~/.termux/termux.properties con:\n       allow-external-apps=true\n\n3) TERMUX\n   - allow-external-apps=true y binarios:\n       pkg install nmap curl whatweb nikto\n       sqlmap: pip install sqlmap\n\n4) SHELL LOCAL\n   Solo utilidades del sandbox de la app.\n\nSin root ni Termux solo funcionan http, dns y tcp nativos.\nPulsa «Probar ejecución de comandos» para ver qué backend responde.";
    }

    private final void profileDialog() {
        final EditText name = UiKt.edit$default(this.act, "Nombre (p. ej. OpenAI)", null, false, false, 14, null);
        final EditText url = UiKt.edit$default(this.act, "Base URL", "https://api.openai.com/v1", true, false, 8, null);
        final EditText key = UiKt.edit$default(this.act, "API key (opcional en Ollama)", null, true, false, 10, null);
        final EditText model = UiKt.edit$default(this.act, "Modelo (p. ej. gpt-4o-mini)", null, false, false, 14, null);
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setPadding(UiKt.dp(this.act, 20), UiKt.dp(this.act, 14), UiKt.dp(this.act, 20), UiKt.dp(this.act, 14));
        box.addView(UiKt.tv$default(this.act, "Perfil LLM", 18.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        box.addView(name, UiKt.lpTop(this.act, 10));
        box.addView(url, UiKt.lpTop(this.act, 8));
        box.addView(key, UiKt.lpTop(this.act, 8));
        box.addView(model, UiKt.lpTop(this.act, 8));
        box.addView(UiKt.tv$default(this.act, "La API key se cifra con Android Keystore (AES-GCM) antes de guardarse.", 11.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        final AlertDialog d = new AlertDialog.Builder(this.act, R.style.ArtexDialog).setView(box).setPositiveButton("Guardar", (DialogInterface.OnClickListener) null).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).create();
        d.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SettingsScreen.profileDialog$lambda$17(d, name, url, model, key, SettingsScreen.this, dialogInterface);
            }
        });
        d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void profileDialog$lambda$17(final AlertDialog $d, final EditText $name, final EditText $url, final EditText $model, final EditText $key, final SettingsScreen this$0, DialogInterface it) {
        $d.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.honer.artexmobile.SettingsScreen$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsScreen.profileDialog$lambda$17$lambda$16($name, $url, $model, $key, $d, this$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void profileDialog$lambda$17$lambda$16(EditText $name, EditText $url, EditText $model, EditText $key, AlertDialog $d, SettingsScreen this$0, View it) {
        String n = StringsKt.trim((CharSequence) $name.getText().toString()).toString();
        String u = StringsKt.trim((CharSequence) $url.getText().toString()).toString();
        String m = StringsKt.trim((CharSequence) $model.getText().toString()).toString();
        if (!(u.length() == 0)) {
            if (!(m.length() == 0)) {
                Db db = Db.INSTANCE;
                String str = n;
                if (StringsKt.isBlank(str)) {
                    str = m;
                }
                long id = db.addProfile(str, u, StringsKt.trim((CharSequence) $key.getText().toString()).toString(), m);
                if (Db.INSTANCE.activeProfileId() == 0) {
                    Db.INSTANCE.setActiveProfile(id);
                }
                $d.dismiss();
                this$0.render();
                return;
            }
        }
        $url.setError("Base URL y modelo son obligatorios");
    }
}
