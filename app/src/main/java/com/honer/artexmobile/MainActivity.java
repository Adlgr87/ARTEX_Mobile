package com.honer.artexmobile;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MainActivity extends AppCompatActivity {
    private FrameLayout host;
    private View screen;
    private TextView statusView;
    private LinearLayout tabsHost;
    private final List<String> tabs = java.util.Arrays.asList("Panel", "Motor", "Terminal", "Hallazgos", "Grafo", "Ajustes");
    private int index = -1;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable tick = new Runnable() {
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
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(UiKt.getC_BG());
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.VERTICAL);
        head.setPadding(UiKt.dp(this, 16), UiKt.dp(this, 12), UiKt.dp(this, 16), UiKt.dp(this, 4));
        head.addView(UiKt.tv$default(this, "ARTEX Mobile", 21.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        head.addView(UiKt.tv$default(this, "Pentest autónomo · panel, motor local y terminal", 12.0f, UiKt.getC_MUTED(), false, false, 24, null));
        TextView st = UiKt.tv$default(this, "Privilegios: comprobando…", 11.5f, UiKt.getC_MUTED(), false, false, 24, null);
        head.addView(st);
        this.statusView = st;
        root.addView(head);
        this.tabsHost = new LinearLayout(this);
        this.tabsHost.setOrientation(LinearLayout.HORIZONTAL);
        HorizontalScrollView tabsScroll = new HorizontalScrollView(this);
        tabsScroll.setHorizontalScrollBarEnabled(false);
        tabsScroll.setPadding(UiKt.dp(this, 8), UiKt.dp(this, 4), UiKt.dp(this, 8), UiKt.dp(this, 4));
        tabsScroll.addView(this.tabsHost, new HorizontalScrollView.LayoutParams(-2, -2));
        root.addView(tabsScroll);
        this.host = new FrameLayout(this);
        root.addView(this.host, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(root);
        select(0);
    }

    private final void buildTabs() {
        LinearLayout host = this.tabsHost;
        if (host == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabsHost");
            host = null;
        }
        host.removeAllViews();
        for (int i = 0; i < this.tabs.size(); i++) {
            final int index = i;
            TextView tab = UiKt.tab(this, this.tabs.get(i), i == this.index, new Function0() {
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.buildTabs$lambda$2$lambda$1$lambda$0(MainActivity.this, index);
                }
            });
            tab.setMinWidth(UiKt.dp(this, 88));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
            lp.leftMargin = UiKt.dp(this, 3);
            lp.rightMargin = UiKt.dp(this, 3);
            host.addView(tab, lp);
        }
    }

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
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.refreshPriv$lambda$4(MainActivity.this, sv);
            }
        }).start();
    }
    public static final void refreshPriv$lambda$4(MainActivity this$0, final TextView $sv) {
        Priv priv = Priv.INSTANCE;
        Context applicationContext = this$0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String line = "Privilegios: " + priv.refreshStatus(applicationContext);
        this$0.runOnUiThread(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.refreshPriv$lambda$4$lambda$3($sv, line);
            }
        });
    }
    public static final void refreshPriv$lambda$4$lambda$3(TextView $sv, String $line) {
        $sv.setText($line);
    }

    public final void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 31);
                }
            } catch (Exception e) {
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Backup.onActivityResult(this, requestCode, resultCode, data);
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
