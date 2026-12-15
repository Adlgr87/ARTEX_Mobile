package com.honer.artexmobile;

import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GraphScreen.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/honer/artexmobile/GraphScreen;", "Landroid/widget/LinearLayout;", "Lcom/honer/artexmobile/Refreshable;", "act", "Lcom/honer/artexmobile/MainActivity;", "<init>", "(Lcom/honer/artexmobile/MainActivity;)V", "gv", "Lcom/honer/artexmobile/GraphView;", "info", "Landroid/widget/TextView;", "lastSig", "", "currentTask", "Lcom/honer/artexmobile/Task;", "refresh", "", "render", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GraphScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private final GraphView gv;
    private final TextView info;
    private String lastSig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.gv = new GraphView(this.act);
        this.info = UiKt.tv$default(this.act, "", 13.0f, UiKt.getC_MUTED(), false, false, 24, null);
        this.lastSig = "";
        setOrientation(1);
        this.info.setPadding(UiKt.dp(this.act, 14), UiKt.dp(this.act, 8), UiKt.dp(this.act, 14), UiKt.dp(this.act, 4));
        addView(this.info);
        addView(this.gv, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        render();
    }

    private final Task currentTask() {
        long fid = Db.INSTANCE.settingInt("focus_task", 0);
        Task task = fid > 0 ? Db.INSTANCE.task(fid) : null;
        return task == null ? (Task) CollectionsKt.firstOrNull((List) Db.INSTANCE.tasks()) : task;
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
        int count$iv;
        Task t = currentTask();
        if (t == null) {
            GraphScreen $this$refresh_u24lambda_u240 = this;
            if (Intrinsics.areEqual($this$refresh_u24lambda_u240.lastSig, "none")) {
                return;
            }
            $this$refresh_u24lambda_u240.lastSig = "none";
            $this$refresh_u24lambda_u240.render();
            return;
        }
        long id = t.getId();
        int size = Db.INSTANCE.intents(t.getId()).size();
        Iterable $this$count$iv = Db.INSTANCE.intents(t.getId());
        int count$iv2 = 0;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Intent it = (Intent) element$iv;
                if (Intrinsics.areEqual(it.getStatus(), "done") && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int size2 = Db.INSTANCE.facts(t.getId(), 200).size();
        int size3 = Db.INSTANCE.findings(t.getId()).size();
        Iterable $this$count$iv2 = Db.INSTANCE.assets(t.getId());
        if (!($this$count$iv2 instanceof Collection) || !((Collection) $this$count$iv2).isEmpty()) {
            count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                Asset it2 = (Asset) element$iv2;
                if (it2.getTested() && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String sig = id + ":" + size + ":" + count$iv + ":" + size2 + ":" + size3 + ":" + count$iv2 + "/" + Db.INSTANCE.assets(t.getId()).size();
        if (Intrinsics.areEqual(sig, this.lastSig)) {
            return;
        }
        this.lastSig = sig;
        render();
    }

    private final void render() {
        int count$iv;
        Task t = currentTask();
        if (t == null) {
            this.info.setText("Sin tareas: crea una en la pestaña Motor");
            this.gv.setData(null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
            return;
        }
        List intents = Db.INSTANCE.intents(t.getId());
        List facts = Db.INSTANCE.facts(t.getId(), 200);
        List findings = Db.INSTANCE.findings(t.getId());
        List assets = Db.INSTANCE.assets(t.getId());
        TextView textView = this.info;
        long id = t.getId();
        String m177short = ToolsKt.m177short(t.getGoal(), 60);
        int size = intents.size();
        int size2 = facts.size();
        int size3 = findings.size();
        List $this$count$iv = assets;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Asset it = (Asset) element$iv;
                if (it.getTested() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        textView.setText("Tarea #" + id + " · " + m177short + "\n" + size + " intents · " + size2 + " facts · " + size3 + " hallazgos · " + count$iv + "/" + assets.size() + " activos probados");
        this.gv.setData(t, intents, facts, findings, assets);
    }
}
