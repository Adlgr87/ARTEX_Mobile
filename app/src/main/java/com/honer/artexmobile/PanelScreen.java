package com.honer.artexmobile;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.honer.artexmobile.Net;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: PanelScreen.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0001H\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u000fH\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0001H\u0002J\b\u0010 \u001a\u00020\u0001H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0018H\u0002J\u0006\u0010%\u001a\u00020\u000fJ\b\u0010&\u001a\u00020\u0018H\u0002J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/honer/artexmobile/PanelScreen;", "Landroid/widget/LinearLayout;", "Lcom/honer/artexmobile/Refreshable;", "act", "Lcom/honer/artexmobile/MainActivity;", "<init>", "(Lcom/honer/artexmobile/MainActivity;)V", "web", "Landroid/webkit/WebView;", "urlEdit", "Landroid/widget/EditText;", "wrap", "scroll", "Landroid/widget/ScrollView;", "webMode", "", "pState", "", "pDetail", "lastSig", "cleanUrl", "isLocalUrl", "u", "detachWeb", "", "refresh", "render", "buildSwitch", "switchMode", "w", "renderWeb", "infoCard", "errorCard", "saveUrl", "go", "reloadOrProbe", "probe", "handleBack", "renderLocal", "hhmm", "ts", "", "kfmt", "n", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PanelScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private String lastSig;
    private String pDetail;
    private String pState;
    private final ScrollView scroll;
    private final EditText urlEdit;
    private final WebView web;
    private boolean webMode;
    private final LinearLayout wrap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.web = new WebView(this.act);
        this.urlEdit = UiKt.edit$default(this.act, "http://192.168.1.20:8787", cleanUrl(), true, false, 8, null);
        this.wrap = new LinearLayout(this.act);
        this.scroll = new ScrollView(this.act);
        this.webMode = Intrinsics.areEqual(Db.INSTANCE.setting("panel_mode", "local"), "web");
        this.pState = "idle";
        this.pDetail = "";
        this.lastSig = "";
        setOrientation(1);
        setBackgroundColor(UiKt.getC_BG());
        this.wrap.setOrientation(1);
        this.wrap.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 6), UiKt.dp(this.act, 12), UiKt.dp(this.act, 26));
        this.scroll.addView(this.wrap);
        this.web.getSettings().setJavaScriptEnabled(true);
        this.web.getSettings().setDomStorageEnabled(true);
        this.web.getSettings().setLoadWithOverviewMode(true);
        this.web.getSettings().setUseWideViewPort(true);
        this.web.setBackgroundColor(UiKt.getC_BG());
        this.web.setWebViewClient(new WebViewClient() { // from class: com.honer.artexmobile.PanelScreen.1
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request == null || request.isForMainFrame()) {
                    PanelScreen.this.pState = "fail";
                    PanelScreen panelScreen = PanelScreen.this;
                    CharSequence charSequence = error != null ? error.getDescription() : null;
                    panelScreen.pDetail = charSequence != null ? charSequence.toString() : "";
                    PanelScreen.this.render();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                if (request != null && request.isForMainFrame() && errorResponse != null && errorResponse.getStatusCode() >= 400) {
                    PanelScreen.this.pState = "fail";
                    PanelScreen.this.pDetail = "El servidor respondió HTTP " + errorResponse.getStatusCode();
                    PanelScreen.this.render();
                }
            }
        });
        this.web.setWebChromeClient(new AnonymousClass2());
        render();
    }

    /* compiled from: PanelScreen.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J0\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"com/honer/artexmobile/PanelScreen$2", "Landroid/webkit/WebChromeClient;", "onJsAlert", "", "view", "Landroid/webkit/WebView;", "url", "", "message", "result", "Landroid/webkit/JsResult;", "onJsConfirm", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    /* renamed from: com.honer.artexmobile.PanelScreen$2, reason: invalid class name */
    public final class AnonymousClass2 extends WebChromeClient {
        AnonymousClass2() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
            if (result == null) {
                return false;
            }
            new AlertDialog.Builder(PanelScreen.this.act, R.style.ArtexDialog).setTitle("Panel ARTEX").setMessage(message == null ? "" : message).setPositiveButton("Aceptar", new DialogInterface.OnClickListener() { // from class: com.honer.artexmobile.PanelScreen$2$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    result.confirm();
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.honer.artexmobile.PanelScreen$2$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    result.cancel();
                }
            }).show();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
            if (result == null) {
                return false;
            }
            new AlertDialog.Builder(PanelScreen.this.act, R.style.ArtexDialog).setTitle("Panel ARTEX").setMessage(message == null ? "" : message).setPositiveButton("Aceptar", new DialogInterface.OnClickListener() { // from class: com.honer.artexmobile.PanelScreen$2$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    result.confirm();
                }
            }).setNegativeButton("Cancelar", new DialogInterface.OnClickListener() { // from class: com.honer.artexmobile.PanelScreen$2$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    result.cancel();
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.honer.artexmobile.PanelScreen$2$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    result.cancel();
                }
            }).show();
            return true;
        }
    }

    private final String cleanUrl() {
        return Net.INSTANCE.normalize(Db.INSTANCE.setting("panel_url", ""));
    }

    private final boolean isLocalUrl(String u) {
        String h = "";
        try {
            String host = Uri.parse(u).getHost();
            if (host == null) {
                host = "";
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            h = lowerCase;
        } catch (Exception e) {
        }
        return Intrinsics.areEqual(h, "localhost") || Intrinsics.areEqual(h, "127.0.0.1") || Intrinsics.areEqual(h, "::1") || Intrinsics.areEqual(h, "[::1]") || Intrinsics.areEqual(h, "10.0.2.2");
    }

    private final void detachWeb() {
        ViewParent parent = this.web.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.web);
        }
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
        if (this.webMode) {
            return;
        }
        Stats s = DbExtKt.stats(Db.INSTANCE);
        int tasks = s.getTasks();
        int running = s.getRunning();
        int waiting = s.getWaiting();
        int done = s.getDone();
        int intentsDone = s.getIntentsDone();
        int findingsOpen = s.getFindingsOpen();
        int assetsTested = s.getAssetsTested();
        int assetsTotal = s.getAssetsTotal();
        int tokens = s.getTokens();
        String joinToString$default = CollectionsKt.joinToString(CollectionsKt.take(Db.INSTANCE.tasks(), 5), ",", "", "", 0, "...", new Function1() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence refresh$lambda$0;
                refresh$lambda$0 = PanelScreen.refresh$lambda$0((Task) obj);
                return refresh$lambda$0;
            }
        });
        Act act = (Act) CollectionsKt.firstOrNull((List) DbExtKt.activityAll(Db.INSTANCE, 1));
        String sig = tasks + ":" + running + ":" + waiting + ":" + done + ":" + intentsDone + ":" + findingsOpen + ":" + assetsTested + "/" + assetsTotal + ":" + tokens + "|" + joinToString$default + "|" + (act != null ? act.getId() : 0L);
        if (!Intrinsics.areEqual(sig, this.lastSig)) {
            this.lastSig = sig;
            final int sy = this.scroll.getScrollY();
            renderLocal();
            this.scroll.post(new Runnable() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    PanelScreen.refresh$lambda$1(PanelScreen.this, sy);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence refresh$lambda$0(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + ":" + it.getStatus() + ":" + it.getUsedTurns();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$1(PanelScreen this$0, int $sy) {
        this$0.scroll.scrollTo(0, $sy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        removeAllViews();
        if (!this.webMode) {
            detachWeb();
        }
        addView(buildSwitch());
        if (!this.webMode) {
            addView(this.scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.lastSig = "";
            renderLocal();
            return;
        }
        renderWeb();
    }

    private final LinearLayout buildSwitch() {
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(0);
        row.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 6), UiKt.dp(this.act, 12), UiKt.dp(this.act, 2));
        LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        lp1.rightMargin = UiKt.dp(this.act, 5);
        row.addView(UiKt.tab(this.act, "Panel local", !this.webMode, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit buildSwitch$lambda$2;
                buildSwitch$lambda$2 = PanelScreen.buildSwitch$lambda$2(PanelScreen.this);
                return buildSwitch$lambda$2;
            }
        }), lp1);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        lp2.leftMargin = UiKt.dp(this.act, 5);
        row.addView(UiKt.tab(this.act, "Panel web · servidor", this.webMode, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit buildSwitch$lambda$3;
                buildSwitch$lambda$3 = PanelScreen.buildSwitch$lambda$3(PanelScreen.this);
                return buildSwitch$lambda$3;
            }
        }), lp2);
        return row;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSwitch$lambda$2(PanelScreen this$0) {
        this$0.switchMode(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildSwitch$lambda$3(PanelScreen this$0) {
        this$0.switchMode(true);
        return Unit.INSTANCE;
    }

    private final void switchMode(boolean w) {
        this.webMode = w;
        Db.INSTANCE.setSetting("panel_mode", w ? "web" : "local");
        if (w) {
            this.pState = "idle";
            this.pDetail = "";
            this.urlEdit.setText(cleanUrl());
            render();
            if (cleanUrl().length() > 0) {
                probe();
                return;
            }
            return;
        }
        render();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    private final void renderWeb() {
        String stText;
        LinearLayout bar = new LinearLayout(this.act);
        bar.setOrientation(0);
        bar.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 8), UiKt.dp(this.act, 12), UiKt.dp(this.act, 2));
        bar.addView(this.urlEdit, new LinearLayout.LayoutParams(0, -2, 1.0f));
        bar.addView(UiKt.chip(this.act, "Ir", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderWeb$lambda$4;
                renderWeb$lambda$4 = PanelScreen.renderWeb$lambda$4(PanelScreen.this);
                return renderWeb$lambda$4;
            }
        }), UiKt.lpLeft(this.act, 6));
        bar.addView(UiKt.chip$default(this.act, "Recargar", UiKt.getC_MUTED(), false, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderWeb$lambda$5;
                renderWeb$lambda$5 = PanelScreen.renderWeb$lambda$5(PanelScreen.this);
                return renderWeb$lambda$5;
            }
        }, 4, null), UiKt.lpLeft(this.act, 6));
        addView(bar);
        String str = this.pState;
        int stateColor = Intrinsics.areEqual(str, "ok") ? UiKt.getC_GREEN() : Intrinsics.areEqual(str, "fail") ? UiKt.getC_RED() : UiKt.getC_MUTED();
        String str2 = this.pState;
        switch (str2.hashCode()) {
            case -309544851:
                if (str2.equals("probing")) {
                    stText = "Comprobando servidor…";
                    break;
                }
                stText = "Sin comprobar · escribe la dirección de tu instancia ARTEX";
                break;
            case 3548:
                if (str2.equals("ok")) {
                    stText = "Servidor conectado · " + this.pDetail;
                    break;
                }
                stText = "Sin comprobar · escribe la dirección de tu instancia ARTEX";
                break;
            case 3135262:
                if (str2.equals("fail")) {
                    stText = "Sin conexión · " + this.pDetail;
                    break;
                }
                stText = "Sin comprobar · escribe la dirección de tu instancia ARTEX";
                break;
            default:
                stText = "Sin comprobar · escribe la dirección de tu instancia ARTEX";
                break;
        }
        TextView stv = UiKt.tv$default(this.act, stText, 11.5f, stateColor, false, true, 8, null);
        stv.setPadding(UiKt.dp(this.act, 14), 0, UiKt.dp(this.act, 14), UiKt.dp(this.act, 4));
        addView(stv);
        String str3 = this.pState;
        switch (str3.hashCode()) {
            case -309544851:
                if (str3.equals("probing")) {
                    detachWeb();
                    TextView tv = UiKt.tv$default(this.act, "Conectando con el servidor ARTEX…", 13.0f, UiKt.getC_MUTED(), false, false, 24, null);
                    tv.setPadding(UiKt.dp(this.act, 14), UiKt.dp(this.act, 14), UiKt.dp(this.act, 14), 0);
                    addView(tv);
                    return;
                }
                break;
            case 3548:
                if (str3.equals("ok")) {
                    detachWeb();
                    addView(this.web, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                    return;
                }
                break;
            case 3135262:
                if (str3.equals("fail")) {
                    detachWeb();
                    addView(errorCard());
                    return;
                }
                break;
        }
        detachWeb();
        addView(infoCard());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderWeb$lambda$4(PanelScreen this$0) {
        this$0.go();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderWeb$lambda$5(PanelScreen this$0) {
        this$0.reloadOrProbe();
        return Unit.INSTANCE;
    }

    private final LinearLayout infoCard() {
        LinearLayout b = UiKt.box(this.act);
        b.setPadding(UiKt.dp(this.act, 16), UiKt.dp(this.act, 16), UiKt.dp(this.act, 16), UiKt.dp(this.act, 16));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(UiKt.dp(this.act, 12), UiKt.dp(this.act, 10), UiKt.dp(this.act, 12), 0);
        b.setLayoutParams(lp);
        b.addView(UiKt.tv$default(this.act, "Abrir el panel web de ARTEX", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        b.addView(UiKt.tv$default(this.act, "El panel web completo (tareas, grafo de exploración, cobertura, tráfico, aprobaciones, agentes, LLM y logs) abre una instancia ARTEX en ejecución: servidor Go + PostgreSQL + Docker.\nEn el teléfono no hay servidor: ejecútalo en tu PC, VPS o Raspberry y escribe aquí su dirección, por ejemplo http://192.168.1.20:8787 (misma red Wi‑Fi) o https://tu-dominio.\nMientras tanto, usa el Panel local o el Motor nativo de la app.", 12.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 8));
        b.addView(UiKt.chip(this.act, "Usar Panel local", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit infoCard$lambda$6;
                infoCard$lambda$6 = PanelScreen.infoCard$lambda$6(PanelScreen.this);
                return infoCard$lambda$6;
            }
        }), UiKt.lpTop(this.act, 12));
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit infoCard$lambda$6(PanelScreen this$0) {
        this$0.switchMode(false);
        return Unit.INSTANCE;
    }

    private final LinearLayout errorCard() {
        LinearLayout b = UiKt.box(this.act);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(UiKt.dp(this.act, 12), UiKt.dp(this.act, 10), UiKt.dp(this.act, 12), 0);
        b.setLayoutParams(lp);
        b.addView(UiKt.tv$default(this.act, "Servidor ARTEX no disponible", 15.0f, UiKt.getC_RED(), true, false, 16, null));
        final String u = cleanUrl();
        MainActivity mainActivity = this.act;
        String str = u;
        if (str.length() == 0) {
            str = "URL vacía";
        }
        b.addView(UiKt.tv$default(mainActivity, ((Object) str) + "\n" + this.pDetail, 12.0f, UiKt.getC_TEXT(), false, true, 8, null), UiKt.lpTop(this.act, 6));
        boolean local = isLocalUrl(u);
        if (local) {
            b.addView(UiKt.tv$default(this.act, "127.0.0.1 / localhost apunta a este mismo teléfono, y en Android no se puede levantar el servidor de ARTEX (Go + PostgreSQL + Docker).\nPon la IP de tu PC o servidor en la red: en el PC, el panel ARTEX escucha en el puerto 8787, así que aquí va http://IP-DEL-PC:8787.", 12.0f, UiKt.getC_YELLOW(), false, false, 24, null), UiKt.lpTop(this.act, 8));
        } else {
            b.addView(UiKt.tv$default(this.act, "Revisa que:\n· Haya una instancia ARTEX en marcha en esa dirección (docker compose up en el servidor).\n· El teléfono esté en la misma red o tengas VPN, y que el firewall permita el puerto.\n· La URL sea la del panel web (p. ej. http://IP:8787).", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 8));
        }
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(0);
        row.setPadding(0, UiKt.dp(this.act, 10), 0, 0);
        row.addView(UiKt.chip(this.act, "Reintentar", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit errorCard$lambda$8;
                errorCard$lambda$8 = PanelScreen.errorCard$lambda$8(PanelScreen.this);
                return errorCard$lambda$8;
            }
        }));
        row.addView(UiKt.chip$default(this.act, "Usar Panel local", UiKt.getC_GREEN(), false, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit errorCard$lambda$9;
                errorCard$lambda$9 = PanelScreen.errorCard$lambda$9(PanelScreen.this);
                return errorCard$lambda$9;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        row.addView(UiKt.chip$default(this.act, "Navegador", UiKt.getC_MUTED(), false, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit errorCard$lambda$10;
                errorCard$lambda$10 = PanelScreen.errorCard$lambda$10(u, PanelScreen.this);
                return errorCard$lambda$10;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        b.addView(row);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCard$lambda$8(PanelScreen this$0) {
        this$0.probe();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCard$lambda$9(PanelScreen this$0) {
        this$0.switchMode(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCard$lambda$10(String $u, PanelScreen this$0) {
        if ($u.length() > 0) {
            try {
                this$0.act.startActivity(new android.content.Intent("android.intent.action.VIEW", Uri.parse($u)));
            } catch (Exception e) {
            }
        }
        return Unit.INSTANCE;
    }

    private final String saveUrl() {
        String u = Net.INSTANCE.normalize(this.urlEdit.getText().toString());
        if ((u.length() > 0) && !Intrinsics.areEqual(u, Db.INSTANCE.setting("panel_url", ""))) {
            Db.INSTANCE.setSetting("panel_url", u);
        }
        return u;
    }

    private final void go() {
        String u = saveUrl();
        if (u.length() == 0) {
            this.urlEdit.setError("Escribe la URL de tu servidor ARTEX");
        } else {
            this.urlEdit.setText(u);
            probe();
        }
    }

    private final void reloadOrProbe() {
        String u = saveUrl();
        if (u.length() == 0) {
            this.urlEdit.setError("Escribe la URL de tu servidor ARTEX");
        } else if (!Intrinsics.areEqual(this.pState, "ok") || !Intrinsics.areEqual(this.web.getUrl(), u)) {
            probe();
        } else {
            this.web.reload();
        }
    }

    private final void probe() {
        final String u = cleanUrl();
        if (u.length() == 0) {
            this.pState = "idle";
            this.pDetail = "";
            render();
        } else if (isLocalUrl(u)) {
            this.pState = "fail";
            this.pDetail = "127.0.0.1 / localhost es este mismo teléfono: ahí no hay ningún servidor ARTEX";
            render();
        } else {
            this.pState = "probing";
            this.pDetail = "";
            render();
            new Thread(new Runnable() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    PanelScreen.probe$lambda$12(u, PanelScreen.this);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$12(final String $u, final PanelScreen this$0) {
        final Net.Probe r = Net.probe$default(Net.INSTANCE, $u, 0, 2, null);
        this$0.act.runOnUiThread(new Runnable() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                PanelScreen.probe$lambda$12$lambda$11(this$0, $u, r);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$12$lambda$11(PanelScreen this$0, String $u, Net.Probe $r) {
        if (this$0.webMode && !this$0.isLocalUrl($u)) {
            this$0.pState = $r.getOk() ? "ok" : "fail";
            this$0.pDetail = $r.getDetail();
            this$0.render();
            if (!$r.getOk() || Intrinsics.areEqual(this$0.web.getUrl(), $u)) {
                return;
            }
            this$0.web.loadUrl($u);
        }
    }

    public final boolean handleBack() {
        if (this.webMode && Intrinsics.areEqual(this.pState, "ok") && this.web.canGoBack()) {
            this.web.goBack();
            return true;
        }
        return false;
    }

    private final void renderLocal() {
        String str;
        this.wrap.removeAllViews();
        Stats s = DbExtKt.stats(Db.INSTANCE);
        String url = cleanUrl();
        this.wrap.addView(UiKt.tv$default(this.act, "Panel local · estado del motor en este teléfono", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        LinearLayout srv = UiKt.box(this.act);
        srv.addView(UiKt.tv$default(this.act, "Instancia ARTEX (panel web)", 13.0f, UiKt.getC_TEXT(), true, false, 16, null));
        MainActivity mainActivity = this.act;
        if (url.length() == 0) {
            str = "Sin configurar. El panel web completo abre una instancia ARTEX (Go + PostgreSQL + Docker) en tu PC o servidor; en el teléfono no hay servidor.";
        } else {
            str = isLocalUrl(url) ? "Configurada en " + url + ", que es este mismo teléfono: aquí no puede correr el servidor ARTEX. Cambia la URL por la IP de tu PC o servidor." : "Configurada: " + url;
        }
        srv.addView(UiKt.tv$default(mainActivity, str, 12.0f, isLocalUrl(url) ? UiKt.getC_YELLOW() : UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        srv.addView(UiKt.chip$default(this.act, url.length() == 0 ? "Configurar y abrir panel web" : "Abrir panel web", UiKt.getC_ACCENT(), false, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderLocal$lambda$13;
                renderLocal$lambda$13 = PanelScreen.renderLocal$lambda$13(PanelScreen.this);
                return renderLocal$lambda$13;
            }
        }, 4, null), UiKt.lpTop(this.act, 8));
        this.wrap.addView(srv, UiKt.lpTop(this.act, 8));
        LinearLayout m = UiKt.box(this.act);
        m.addView(UiKt.tv$default(this.act, "Resumen del motor", 13.0f, UiKt.getC_TEXT(), true, false, 16, null));
        m.addView(UiKt.tv$default(this.act, "Tareas: " + s.getTasks() + " · en curso " + s.getRunning() + " · esperan aprobación " + s.getWaiting() + " · terminadas " + s.getDone(), 12.5f, UiKt.getC_TEXT(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        String str2 = "/";
        m.addView(UiKt.tv$default(this.act, "Intents ejecutados: " + s.getIntentsDone() + "/" + s.getIntents(), 12.5f, UiKt.getC_TEXT(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        m.addView(UiKt.tv$default(this.act, "Hallazgos abiertos: " + s.getFindingsOpen() + " de " + s.getFindingsTotal(), 12.5f, UiKt.getC_TEXT(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        m.addView(UiKt.tv$default(this.act, "Activos probados: " + s.getAssetsTested() + "/" + s.getAssetsTotal(), 12.5f, UiKt.getC_TEXT(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        float frac = s.getAssetsTotal() > 0 ? s.getAssetsTested() / s.getAssetsTotal() : 0.0f;
        Object obj = null;
        m.addView(UiKt.bar$default(this.act, frac, 0, 2, null), UiKt.lpTop(this.act, 4));
        m.addView(UiKt.tv$default(this.act, "Tokens usados: " + kfmt(s.getTokens()), 12.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        Iterable $this$firstOrNull$iv = Db.INSTANCE.profiles();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv = it.next();
            LlmProfile it2 = (LlmProfile) element$iv;
            if (it2.getId() == Db.INSTANCE.activeProfileId()) {
                obj = element$iv;
                break;
            }
        }
        LlmProfile llmProfile = (LlmProfile) obj;
        if (llmProfile == null) {
            llmProfile = (LlmProfile) CollectionsKt.firstOrNull((List) Db.INSTANCE.profiles());
        }
        LlmProfile prof = llmProfile;
        if (prof == null) {
            m.addView(UiKt.tv$default(this.act, "LLM: sin perfil activo → Ajustes → + Perfil LLM", 12.5f, UiKt.getC_YELLOW(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        } else {
            m.addView(UiKt.tv$default(this.act, "LLM: " + prof.getName() + " · " + prof.getModel(), 12.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        }
        m.addView(UiKt.tv$default(this.act, "Ejecución: " + Priv.INSTANCE.cachedStatus(), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        this.wrap.addView(m, UiKt.lpTop(this.act, 10));
        this.wrap.addView(UiKt.tv$default(this.act, "Tareas recientes", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        List<Task> ts = CollectionsKt.take(Db.INSTANCE.tasks(), 5);
        if (ts.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "Sin tareas todavía. Crea una en la pestaña Motor.", 12.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        }
        for (Task t : ts) {
            LinearLayout b = UiKt.box(this.act);
            String str3 = str2;
            Stats s2 = s;
            b.addView(UiKt.tv$default(this.act, "#" + t.getId() + " · " + ToolsKt.m177short(t.getGoal(), 70), 13.5f, UiKt.getC_TEXT(), true, false, 16, null));
            LinearLayout row = new LinearLayout(this.act);
            row.setOrientation(0);
            row.setPadding(0, UiKt.dp(this.act, 6), 0, 0);
            row.addView(UiKt.statusChip(this.act, t.getStatus()));
            MainActivity mainActivity2 = this.act;
            int usedTurns = t.getUsedTurns();
            int budgetTurns = t.getBudgetTurns();
            String m177short = ToolsKt.m177short(t.getScope(), 30);
            String url2 = url;
            StringBuilder append = new StringBuilder().append("  ").append(usedTurns);
            str2 = str3;
            row.addView(UiKt.tv$default(mainActivity2, append.append(str2).append(budgetTurns).append(" turnos · scope ").append(m177short).toString(), 12.0f, UiKt.getC_MUTED(), false, false, 24, null));
            b.addView(row);
            this.wrap.addView(b, UiKt.lpTop(this.act, 8));
            s = s2;
            url = url2;
        }
        this.wrap.addView(UiKt.chip(this.act, "Ir a Motor", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderLocal$lambda$15;
                renderLocal$lambda$15 = PanelScreen.renderLocal$lambda$15(PanelScreen.this);
                return renderLocal$lambda$15;
            }
        }), UiKt.lpTop(this.act, 12));
        List acts = DbExtKt.activityAll(Db.INSTANCE, 12);
        this.wrap.addView(UiKt.tv$default(this.act, "Actividad reciente", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        LinearLayout linearLayout = this.wrap;
        MainActivity mainActivity3 = this.act;
        String joinToString$default = CollectionsKt.joinToString(acts, "\n", "", "", 0, "...", new Function1() { // from class: com.honer.artexmobile.PanelScreen$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                CharSequence renderLocal$lambda$16;
                renderLocal$lambda$16 = PanelScreen.renderLocal$lambda$16(PanelScreen.this, (Act) obj2);
                return renderLocal$lambda$16;
            }
        });
        if (StringsKt.isBlank(joinToString$default)) {
            joinToString$default = "(vacía)";
        }
        linearLayout.addView(UiKt.tv$default(mainActivity3, joinToString$default, 11.5f, UiKt.getC_MUTED(), false, true, 8, null), UiKt.lpTop(this.act, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderLocal$lambda$13(PanelScreen this$0) {
        this$0.switchMode(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderLocal$lambda$15(PanelScreen this$0) {
        this$0.act.goTo(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderLocal$lambda$16(PanelScreen this$0, Act it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.hhmm(it.getTs()) + " [" + it.getKind() + "] " + ToolsKt.m177short(it.getMessage(), 110);
    }

    private final String hhmm(long ts) {
        String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(ts));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String kfmt(int n) {
        if (n < 1000) {
            return String.valueOf(n);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.1fk", Arrays.copyOf(new Object[]{Float.valueOf(n / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
