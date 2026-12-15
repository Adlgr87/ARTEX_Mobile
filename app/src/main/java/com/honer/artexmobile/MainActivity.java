package com.honer.artexmobile;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000eJ\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u0006\u0010\u001f\u001a\u00020\u0017J\b\u0010 \u001a\u00020\u0017H\u0014J\b\u0010!\u001a\u00020\u0017H\u0014J\b\u0010\"\u001a\u00020\u0017H\u0014J\b\u0010#\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006$"}, d2 = {"Lcom/honer/artexmobile/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "tabsHost", "Landroid/widget/LinearLayout;", "host", "Landroid/widget/FrameLayout;", "statusView", "Landroid/widget/TextView;", "rows", "", "", "index", "", "screen", "Landroid/view/View;", "handler", "Landroid/os/Handler;", "tick", "com/honer/artexmobile/MainActivity$tick$1", "Lcom/honer/artexmobile/MainActivity$tick$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "buildTabs", "goTo", "i", "select", "refreshPriv", "askNotificationPermission", "onResume", "onPause", "onDestroy", "onBackPressed", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MainActivity extends AppCompatActivity {
    private FrameLayout host;
    private View screen;
    private TextView statusView;
    private LinearLayout tabsHost;
    private final List<List<String>> rows = java.util.Arrays.asList(java.util.Arrays.asList("Panel", "Motor", "Terminal"), java.util.Arrays.asList("Hallazgos", "Grafo", "Ajustes"));
    private int index = -1;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable tick = new Runnable() { // from class: com.honer.artexmobile.MainActivity$tick$1
        @Override // java.lang.Runnable
        public void run() {
            KeyEvent.Callback callback;
            Handler handler;
            callback = MainActivity.this.screen;
            Refreshable refreshable = callback instanceof Refreshable ? (Refreshable) callback : null;
            if (refreshable != null) {
                refreshable.refresh();
            }
            handler = MainActivity.this.handler;
            handler.postDelayed(this, 1800L);
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Db.INSTANCE.init(this);
        getWindow().setBackgroundDrawable(new ColorDrawable(UiKt.getC_BG()));
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setBackgroundColor(UiKt.getC_BG());
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(1);
        head.setPadding(UiKt.dp(this, 16), UiKt.dp(this, 12), UiKt.dp(this, 16), UiKt.dp(this, 4));
        head.addView(UiKt.tv$default(this, "ARTEX Mobile", 21.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        head.addView(UiKt.tv$default(this, "Pentest autónomo · panel, motor local y terminal", 12.0f, UiKt.getC_MUTED(), false, false, 24, null));
        TextView st = UiKt.tv$default(this, "Privilegios: comprobando…", 11.5f, UiKt.getC_MUTED(), false, false, 24, null);
        head.addView(st);
        this.statusView = st;
        root.addView(head);
        this.tabsHost = new LinearLayout(this);
        LinearLayout linearLayout = this.tabsHost;
        FrameLayout frameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabsHost");
            linearLayout = null;
        }
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.tabsHost;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabsHost");
            linearLayout2 = null;
        }
        root.addView(linearLayout2);
        this.host = new FrameLayout(this);
        FrameLayout frameLayout2 = this.host;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        } else {
            frameLayout = frameLayout2;
        }
        root.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(root);
        select(0);
    }

    private final void buildTabs() {
        LinearLayout linearLayout = this.tabsHost;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabsHost");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        Iterable $this$forEachIndexed$iv = this.rows;
        int $i$f$forEachIndexed = 0;
        int r = 0;
        Iterator it = $this$forEachIndexed$iv.iterator();
        while (it.hasNext()) {
            Object item$iv = it.next();
            int index$iv = r + 1;
            if (r < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterable titles = (List) item$iv;
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(0);
            MainActivity mainActivity = this;
            row.setPadding(UiKt.dp(this, 8), r == 0 ? UiKt.dp(mainActivity, 6) : UiKt.dp(mainActivity, 2), UiKt.dp(this, 8), r == 1 ? UiKt.dp(this, 6) : 0);
            Iterable $this$forEachIndexed$iv2 = titles;
            int k = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv2) {
                int index$iv2 = k + 1;
                if (k < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                String t = (String) item$iv2;
                Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv2;
                final int i = (r * 3) + k;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                int r2 = r;
                Iterator it2 = it;
                Object item$iv3 = item$iv;
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1.0f);
                lp.leftMargin = UiKt.dp(this, 3);
                lp.rightMargin = UiKt.dp(this, 3);
                row.addView(UiKt.tab(this, t, i == this.index, new Function0() { // from class: com.honer.artexmobile.MainActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit buildTabs$lambda$2$lambda$1$lambda$0;
                        buildTabs$lambda$2$lambda$1$lambda$0 = MainActivity.buildTabs$lambda$2$lambda$1$lambda$0(MainActivity.this, i);
                        return buildTabs$lambda$2$lambda$1$lambda$0;
                    }
                }), lp);
                k = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $this$forEachIndexed$iv2 = $this$forEachIndexed$iv4;
                r = r2;
                it = it2;
                item$iv = item$iv3;
            }
            Iterable $this$forEachIndexed$iv5 = $this$forEachIndexed$iv;
            int $i$f$forEachIndexed3 = $i$f$forEachIndexed;
            Iterator it3 = it;
            LinearLayout linearLayout2 = this.tabsHost;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabsHost");
                linearLayout2 = null;
            }
            linearLayout2.addView(row);
            r = index$iv;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv5;
            $i$f$forEachIndexed = $i$f$forEachIndexed3;
            it = it3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTabs$lambda$2$lambda$1$lambda$0(MainActivity this$0, int $i) {
        this$0.select($i);
        return Unit.INSTANCE;
    }

    public final void goTo(int i) {
        select(i);
    }

    private final void select(int i) {
        View v;
        if (i == this.index) {
            return;
        }
        this.index = i;
        buildTabs();
        this.handler.removeCallbacks(this.tick);
        switch (i) {
            case 0:
                v = new PanelScreen(this);
                break;
            case 1:
                v = new EngineScreen(this);
                break;
            case 2:
                v = new TerminalScreen(this);
                break;
            case 3:
                v = new FindingsScreen(this);
                break;
            case 4:
                v = new GraphScreen(this);
                break;
            default:
                v = new SettingsScreen(this);
                break;
        }
        this.screen = v;
        FrameLayout frameLayout = this.host;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout3 = this.host;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(v, new FrameLayout.LayoutParams(-1, -1));
        this.handler.postDelayed(this.tick, 1200L);
    }

    private final void refreshPriv() {
        final TextView sv = this.statusView;
        if (sv == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.honer.artexmobile.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.refreshPriv$lambda$4(MainActivity.this, sv);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshPriv$lambda$4(MainActivity this$0, final TextView $sv) {
        Priv priv = Priv.INSTANCE;
        Context applicationContext = this$0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String line = "Privilegios: " + priv.refreshStatus(applicationContext);
        this$0.runOnUiThread(new Runnable() { // from class: com.honer.artexmobile.MainActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.refreshPriv$lambda$4$lambda$3($sv, line);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshPriv$lambda$4$lambda$3(TextView $sv, String $line) {
        $sv.setText($line);
    }

    public final void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 31);
                }
            } catch (Exception e) {
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.handler.removeCallbacks(this.tick);
        this.handler.postDelayed(this.tick, 1500L);
        refreshPriv();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.handler.removeCallbacks(this.tick);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.tick);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View s = this.screen;
        if ((s instanceof PanelScreen) && ((PanelScreen) s).handleBack()) {
            return;
        }
        super.onBackPressed();
    }
}
