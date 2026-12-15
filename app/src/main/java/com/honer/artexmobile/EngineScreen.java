package com.honer.artexmobile;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.text.SimpleDateFormat;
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
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: EngineScreen.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/honer/artexmobile/EngineScreen;", "Landroid/widget/LinearLayout;", "Lcom/honer/artexmobile/Refreshable;", "act", "Lcom/honer/artexmobile/MainActivity;", "<init>", "(Lcom/honer/artexmobile/MainActivity;)V", "scroll", "Landroid/widget/ScrollView;", "wrap", "openTaskId", "", "lastSig", "", "refresh", "", "signature", "render", "renderList", "renderTask", "t", "Lcom/honer/artexmobile/Task;", "hhmm", "ts", "cmdLine", "i", "Lcom/honer/artexmobile/Intent;", "startTask", "stopTask", "approve", "reject", "newTaskDialog", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EngineScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private String lastSig;
    private long openTaskId;
    private final ScrollView scroll;
    private final LinearLayout wrap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.scroll = new ScrollView(this.act);
        this.wrap = new LinearLayout(this.act);
        this.openTaskId = -1L;
        this.lastSig = "";
        setOrientation(1);
        this.wrap.setOrientation(1);
        this.wrap.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 6), UiKt.dp(this.act, 12), UiKt.dp(this.act, 28));
        this.scroll.addView(this.wrap);
        addView(this.scroll, new LinearLayout.LayoutParams(-1, -1));
        render();
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
        String sig = signature();
        if (!Intrinsics.areEqual(sig, this.lastSig)) {
            this.lastSig = sig;
            render();
        }
    }

    private final String signature() {
        StringBuilder sb = new StringBuilder();
        for (Task t : CollectionsKt.take(Db.INSTANCE.tasks(), 6)) {
            sb.append(t.getId()).append(':').append(t.getStatus()).append(':').append(t.getUsedTurns()).append(':').append(t.getUsedTokens()).append('|');
        }
        if (this.openTaskId > 0) {
            for (Intent i : Db.INSTANCE.intents(this.openTaskId)) {
                sb.append(i.getId()).append(':').append(i.getStatus()).append('|');
            }
            sb.append(Db.INSTANCE.facts(this.openTaskId, 200).size()).append('|');
            sb.append(Db.INSTANCE.findings(this.openTaskId).size()).append('|');
            Act act = (Act) CollectionsKt.firstOrNull((List) Db.INSTANCE.activity(this.openTaskId, 1));
            sb.append(act != null ? act.getId() : 0L);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final void render() {
        final int sy = this.scroll.getScrollY();
        this.wrap.removeAllViews();
        Task t = this.openTaskId > 0 ? Db.INSTANCE.task(this.openTaskId) : null;
        if (t == null) {
            this.openTaskId = -1L;
            renderList();
        } else {
            renderTask(t);
        }
        this.scroll.post(new Runnable() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EngineScreen.render$lambda$0(EngineScreen.this, sy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$0(EngineScreen this$0, int $sy) {
        this$0.scroll.scrollTo(0, $sy);
    }

    private final void renderList() {
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(0);
        row.setGravity(16);
        row.addView(UiKt.tv$default(this.act, "Tareas", 18.0f, UiKt.getC_TEXT(), true, false, 16, null), new LinearLayout.LayoutParams(0, -2, 1.0f));
        row.addView(UiKt.chip(this.act, "+ Nueva tarea", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderList$lambda$1;
                renderList$lambda$1 = EngineScreen.renderList$lambda$1(EngineScreen.this);
                return renderList$lambda$1;
            }
        }));
        this.wrap.addView(row);
        List<Task> tasks = Db.INSTANCE.tasks();
        if (tasks.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "No hay tareas. Crea una indicando el objetivo y el scope autorizado (dominios, IPs o CIDR).", 13.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 12));
        }
        for (final Task t : tasks) {
            LinearLayout b = UiKt.box(this.act);
            b.addView(UiKt.tv$default(this.act, "#" + t.getId() + " · " + ToolsKt.m177short(t.getGoal(), 90), 15.0f, UiKt.getC_TEXT(), true, false, 16, null));
            LinearLayout stRow = new LinearLayout(this.act);
            stRow.setOrientation(0);
            stRow.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
            stRow.addView(UiKt.statusChip(this.act, t.getStatus()));
            b.addView(stRow);
            b.addView(UiKt.tv$default(this.act, "Scope: " + ToolsKt.m177short(t.getScope(), 90), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
            b.addView(UiKt.tv$default(this.act, "Turnos " + t.getUsedTurns() + "/" + t.getBudgetTurns() + " · Tokens " + t.getUsedTokens() + "/" + t.getBudgetTokens(), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 2));
            b.addView(UiKt.chip$default(this.act, "Abrir", UiKt.getC_ACCENT(), false, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderList$lambda$2;
                    renderList$lambda$2 = EngineScreen.renderList$lambda$2(EngineScreen.this, t);
                    return renderList$lambda$2;
                }
            }, 4, null), UiKt.lpTop(this.act, 10));
            this.wrap.addView(b, UiKt.lpTop(this.act, 12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderList$lambda$1(EngineScreen this$0) {
        this$0.newTaskDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderList$lambda$2(EngineScreen this$0, Task $t) {
        this$0.openTaskId = $t.getId();
        Db.INSTANCE.setSettingInt("focus_task", (int) $t.getId());
        this$0.lastSig = "";
        this$0.render();
        return Unit.INSTANCE;
    }

    private final void renderTask(final Task t) {
        LinearLayout chips;
        LinearLayout runRow;
        Iterator it;
        LinearLayout head = UiKt.box(this.act);
        head.addView(UiKt.tv$default(this.act, "#" + t.getId() + " · " + t.getGoal(), 16.0f, UiKt.getC_TEXT(), true, false, 16, null));
        head.addView(UiKt.tv$default(this.act, "Scope: " + t.getScope(), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
        LinearLayout chips2 = new LinearLayout(this.act);
        int i = 0;
        chips2.setOrientation(0);
        chips2.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
        chips2.addView(UiKt.statusChip(this.act, t.getStatus()));
        chips2.addView(UiKt.chip$default(this.act, "Turbo: " + (t.getTurbo() ? "ON" : "OFF"), t.getTurbo() ? UiKt.getC_YELLOW() : UiKt.getC_MUTED(), false, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderTask$lambda$3;
                renderTask$lambda$3 = EngineScreen.renderTask$lambda$3(t, EngineScreen.this);
                return renderTask$lambda$3;
            }
        }, 4, null), UiKt.lpLeft(this.act, 8));
        head.addView(chips2);
        head.addView(UiKt.tv$default(this.act, "Turnos " + t.getUsedTurns() + "/" + t.getBudgetTurns() + " · Tokens " + t.getUsedTokens() + "/" + t.getBudgetTokens() + " · Gate " + (t.getGate() ? "ON" : "OFF") + " · Rotación " + (t.getRotate() ? "ON" : "OFF"), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 8));
        LinearLayout runRow2 = new LinearLayout(this.act);
        runRow2.setOrientation(0);
        runRow2.setGravity(16);
        runRow2.setPadding(0, UiKt.dp(this.act, 10), 0, 0);
        boolean running = Engine.INSTANCE.isRunning(t.getId());
        if (running) {
            runRow2.addView(UiKt.chip(this.act, "■ Detener", UiKt.getC_RED(), true, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderTask$lambda$4;
                    renderTask$lambda$4 = EngineScreen.renderTask$lambda$4(EngineScreen.this, t);
                    return renderTask$lambda$4;
                }
            }));
            runRow2.addView(UiKt.tv$default(this.act, "  ejecutando…", 12.0f, UiKt.getC_MUTED(), false, false, 24, null));
        } else if (Intrinsics.areEqual(t.getStatus(), "done")) {
            runRow2.addView(UiKt.chip(this.act, "Reiniciar ciclo", UiKt.getC_ACCENT(), true, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderTask$lambda$5;
                    renderTask$lambda$5 = EngineScreen.renderTask$lambda$5(EngineScreen.this, t);
                    return renderTask$lambda$5;
                }
            }));
        } else {
            runRow2.addView(UiKt.chip(this.act, "▶ Iniciar / Reanudar", UiKt.getC_GREEN(), true, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit renderTask$lambda$6;
                    renderTask$lambda$6 = EngineScreen.renderTask$lambda$6(EngineScreen.this, t);
                    return renderTask$lambda$6;
                }
            }));
            if (Intrinsics.areEqual(t.getStatus(), "waiting_approval")) {
                runRow2.addView(UiKt.tv$default(this.act, "  esperando aprobación abajo", 12.0f, UiKt.getC_YELLOW(), false, false, 24, null));
            }
        }
        head.addView(runRow2);
        head.addView(UiKt.chip$default(this.act, "← Volver a tareas", UiKt.getC_MUTED(), false, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit renderTask$lambda$7;
                renderTask$lambda$7 = EngineScreen.renderTask$lambda$7(EngineScreen.this);
                return renderTask$lambda$7;
            }
        }, 4, null), UiKt.lpTop(this.act, 10));
        this.wrap.addView(head);
        List intents = Db.INSTANCE.intents(t.getId());
        this.wrap.addView(UiKt.tv$default(this.act, "Intents (" + intents.size() + ")", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        if (intents.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "Sin intents todavía. Inicia la tarea para que el planner los proponga.", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        }
        Iterator it2 = CollectionsKt.takeLast(intents, 25).iterator();
        while (it2.hasNext()) {
            final Intent i2 = (Intent) it2.next();
            LinearLayout b = UiKt.box(this.act);
            b.addView(UiKt.tv$default(this.act, i2.getTitle(), 14.0f, UiKt.getC_TEXT(), true, false, 16, null));
            LinearLayout meta = new LinearLayout(this.act);
            meta.setOrientation(i);
            LinearLayout head2 = head;
            meta.setPadding(i, UiKt.dp(this.act, 6), i, i);
            meta.addView(UiKt.chip$default(this.act, i2.getTool(), UiKt.getC_ACCENT(), false, null, 12, null));
            meta.addView(UiKt.statusChip(this.act, i2.getStatus()), UiKt.lpLeft(this.act, 8));
            b.addView(meta);
            b.addView(UiKt.tv$default(this.act, ToolsKt.m177short(cmdLine(i2), 240), 12.0f, UiKt.getC_MUTED(), false, true, 8, null), UiKt.lpTop(this.act, 6));
            if (!Intrinsics.areEqual(i2.getStatus(), "waiting_approval")) {
                chips = chips2;
                runRow = runRow2;
                it = it2;
            } else {
                LinearLayout row2 = new LinearLayout(this.act);
                row2.setOrientation(0);
                chips = chips2;
                row2.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
                runRow = runRow2;
                it = it2;
                row2.addView(UiKt.chip(this.act, "Aprobar", UiKt.getC_GREEN(), true, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit renderTask$lambda$8;
                        renderTask$lambda$8 = EngineScreen.renderTask$lambda$8(EngineScreen.this, t, i2);
                        return renderTask$lambda$8;
                    }
                }));
                row2.addView(UiKt.chip$default(this.act, "Rechazar", UiKt.getC_RED(), false, new Function0() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit renderTask$lambda$9;
                        renderTask$lambda$9 = EngineScreen.renderTask$lambda$9(EngineScreen.this, t, i2);
                        return renderTask$lambda$9;
                    }
                }, 4, null), UiKt.lpLeft(this.act, 8));
                b.addView(row2);
            }
            if (!StringsKt.isBlank(i2.getResult())) {
                b.addView(UiKt.tv$default(this.act, ToolsKt.m177short(i2.getResult(), 340), 12.0f, UiKt.getC_TEXT(), false, true, 8, null), UiKt.lpTop(this.act, 8));
            }
            this.wrap.addView(b, UiKt.lpTop(this.act, 10));
            head = head2;
            chips2 = chips;
            runRow2 = runRow;
            it2 = it;
            i = 0;
        }
        List<Finding> fnd = Db.INSTANCE.findings(t.getId());
        this.wrap.addView(UiKt.tv$default(this.act, "Hallazgos (" + fnd.size() + ")", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        if (fnd.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "Sin hallazgos aún.", 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
        }
        for (Finding f : CollectionsKt.take(fnd, 15)) {
            LinearLayout b2 = UiKt.box(this.act);
            b2.addView(UiKt.tv$default(this.act, f.getTitle(), 14.0f, UiKt.getC_TEXT(), true, false, 16, null));
            b2.addView(UiKt.tv$default(this.act, f.getSeverity() + " · " + f.getPoe() + " · " + f.getStatus() + (StringsKt.isBlank(f.getNote()) ^ true ? " · " + ToolsKt.m177short(f.getNote(), 200) : ""), 12.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 4));
            this.wrap.addView(b2, UiKt.lpTop(this.act, 8));
        }
        List acts = Db.INSTANCE.activity(t.getId(), 40);
        this.wrap.addView(UiKt.tv$default(this.act, "Actividad", 15.0f, UiKt.getC_ACCENT(), true, false, 16, null), UiKt.lpTop(this.act, 16));
        LinearLayout linearLayout = this.wrap;
        MainActivity mainActivity = this.act;
        String joinToString$default = CollectionsKt.joinToString(acts, "\n", "", "", 0, "...", new Function1() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence renderTask$lambda$10;
                renderTask$lambda$10 = EngineScreen.renderTask$lambda$10(EngineScreen.this, (Act) obj);
                return renderTask$lambda$10;
            }
        });
        if (StringsKt.isBlank(joinToString$default)) {
            joinToString$default = "(vacía)";
        }
        linearLayout.addView(UiKt.tv$default(mainActivity, joinToString$default, 12.0f, UiKt.getC_MUTED(), false, true, 8, null), UiKt.lpTop(this.act, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$3(Task $t, EngineScreen this$0) {
        Db.INSTANCE.setTaskTurbo($t.getId(), !$t.getTurbo());
        Db.INSTANCE.addActivity($t.getId(), "task", "Turbo → " + (!$t.getTurbo() ? "ON" : "OFF"));
        this$0.lastSig = "";
        this$0.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$4(EngineScreen this$0, Task $t) {
        this$0.stopTask($t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$5(EngineScreen this$0, Task $t) {
        this$0.startTask($t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$6(EngineScreen this$0, Task $t) {
        this$0.startTask($t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$7(EngineScreen this$0) {
        this$0.openTaskId = -1L;
        this$0.lastSig = "";
        this$0.render();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$8(EngineScreen this$0, Task $t, Intent $i) {
        this$0.approve($t, $i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderTask$lambda$9(EngineScreen this$0, Task $t, Intent $i) {
        this$0.reject($t, $i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderTask$lambda$10(EngineScreen this$0, Act it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.hhmm(it.getTs()) + " [" + it.getKind() + "] " + it.getMessage();
    }

    private final String hhmm(long ts) {
        String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(ts));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final String cmdLine(Intent i) {
        String args;
        try {
            JSONObject o = new JSONObject(i.getArgs());
            String tool = i.getTool();
            switch (tool.hashCode()) {
                case -934411963:
                    if (!tool.equals("retest")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = "retest evidencia #" + o.optLong("evidence_id", 0L);
                        break;
                    }
                case 99625:
                    if (!tool.equals("dns")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = "dns " + o.optString("host", "");
                        break;
                    }
                case 114657:
                    if (!tool.equals("tcp")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = "tcp " + o.optString("host", "") + ":" + o.optInt("port", 0);
                        break;
                    }
                case 3016404:
                    if (!tool.equals("bash")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = o.optString("cmd", i.getArgs());
                        break;
                    }
                case 3213448:
                    if (!tool.equals("http")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = o.optString("method", "GET") + " " + o.optString("url", "");
                        break;
                    }
                case 3565976:
                    if (!tool.equals("tool")) {
                        args = i.getArgs();
                        break;
                    } else {
                        args = o.optString("name", "") + " " + o.optString("target", "") + " " + o.optString("extra", "");
                        break;
                    }
                default:
                    args = i.getArgs();
                    break;
            }
            return args;
        } catch (Exception e) {
            return i.getArgs();
        }
    }

    private final void startTask(Task t) {
        this.act.askNotificationPermission();
        Db.INSTANCE.resetRunning(t.getId());
        Db.INSTANCE.setTaskStatus(t.getId(), "idle");
        Engine engine = Engine.INSTANCE;
        Context applicationContext = this.act.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        engine.start(applicationContext, t.getId());
        this.lastSig = "";
        render();
    }

    private final void stopTask(Task t) {
        Engine.INSTANCE.stop();
        Db.INSTANCE.resetRunning(t.getId());
        Db.INSTANCE.setTaskStatus(t.getId(), "stopped");
        Db.INSTANCE.addActivity(t.getId(), "task", "Detenida por el operador");
        this.lastSig = "";
        render();
    }

    private final void approve(Task t, Intent i) {
        Db.setIntentStatus$default(Db.INSTANCE, i.getId(), "approved", null, 4, null);
        Db.INSTANCE.addActivity(t.getId(), "gate", "Aprobado por el operador: " + ToolsKt.m177short(cmdLine(i), 160));
        Db.INSTANCE.setTaskStatus(t.getId(), "idle");
        this.act.askNotificationPermission();
        Engine engine = Engine.INSTANCE;
        Context applicationContext = this.act.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        engine.start(applicationContext, t.getId());
        this.lastSig = "";
        render();
    }

    private final void reject(Task t, Intent i) {
        Db.setIntentStatus$default(Db.INSTANCE, i.getId(), "rejected", null, 4, null);
        Db.INSTANCE.addActivity(t.getId(), "gate", "Rechazado por el operador: " + ToolsKt.m177short(cmdLine(i), 160));
        Db.INSTANCE.setTaskStatus(t.getId(), "idle");
        Engine engine = Engine.INSTANCE;
        Context applicationContext = this.act.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        engine.start(applicationContext, t.getId());
        this.lastSig = "";
        render();
    }

    private final void newTaskDialog() {
        final EditText goal = UiKt.edit$default(this.act, "Objetivo (p. ej. evaluar la seguridad web de example.com)", null, false, true, 6, null);
        final EditText scope = UiKt.edit$default(this.act, "Scope autorizado: example.com, 10.0.0.0/24", Db.INSTANCE.setting("last_scope", ""), false, false, 12, null);
        final CheckBox gateCb = new CheckBox(this.act);
        gateCb.setText("Target gate: pedir aprobación de comandos");
        gateCb.setChecked(true);
        gateCb.setTextColor(UiKt.getC_TEXT());
        final CheckBox rotCb = new CheckBox(this.act);
        rotCb.setText("Rotación multi-LLM entre perfiles");
        rotCb.setChecked(false);
        rotCb.setTextColor(UiKt.getC_TEXT());
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setPadding(UiKt.dp(this.act, 20), UiKt.dp(this.act, 14), UiKt.dp(this.act, 20), UiKt.dp(this.act, 14));
        box.addView(UiKt.tv$default(this.act, "Nueva tarea", 18.0f, UiKt.getC_ACCENT(), true, false, 16, null));
        box.addView(goal, UiKt.lpTop(this.act, 12));
        box.addView(scope, UiKt.lpTop(this.act, 8));
        if (Db.INSTANCE.profiles().isEmpty()) {
            box.addView(UiKt.tv$default(this.act, "⚠ Sin perfil LLM: la tarea se bloqueará hasta crear uno en Ajustes → + Perfil LLM.", 12.0f, UiKt.getC_YELLOW(), false, false, 24, null), UiKt.lpTop(this.act, 8));
        }
        box.addView(gateCb, UiKt.lpTop(this.act, 8));
        box.addView(rotCb);
        final AlertDialog d = new AlertDialog.Builder(this.act, R.style.ArtexDialog).setView(box).setPositiveButton("Crear", (DialogInterface.OnClickListener) null).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).create();
        d.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                EngineScreen.newTaskDialog$lambda$13(d, goal, scope, gateCb, rotCb, EngineScreen.this, dialogInterface);
            }
        });
        d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void newTaskDialog$lambda$13(final AlertDialog $d, final EditText $goal, final EditText $scope, final CheckBox $gateCb, final CheckBox $rotCb, final EngineScreen this$0, DialogInterface it) {
        $d.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.honer.artexmobile.EngineScreen$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EngineScreen.newTaskDialog$lambda$13$lambda$12($goal, $scope, $gateCb, $rotCb, this$0, $d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void newTaskDialog$lambda$13$lambda$12(EditText $goal, EditText $scope, CheckBox $gateCb, CheckBox $rotCb, EngineScreen this$0, AlertDialog $d, View it) {
        String g = StringsKt.trim((CharSequence) $goal.getText().toString()).toString();
        String s = StringsKt.trim((CharSequence) $scope.getText().toString()).toString();
        if (g.length() == 0) {
            $goal.setError("Falta el objetivo");
            return;
        }
        if (s.length() == 0) {
            $scope.setError("Falta el scope autorizado");
            return;
        }
        long id = Db.INSTANCE.addTask(g, s, Db.INSTANCE.settingInt("budget_tokens", 300000), Db.INSTANCE.settingInt("budget_turns", 40), $gateCb.isChecked(), $rotCb.isChecked());
        Db.INSTANCE.setSetting("last_scope", s);
        Db.INSTANCE.addActivity(id, "task", "Tarea creada. Scope: " + s);
        this$0.openTaskId = id;
        Db.INSTANCE.setSettingInt("focus_task", (int) id);
        this$0.lastSig = "";
        $d.dismiss();
        this$0.render();
    }
}
