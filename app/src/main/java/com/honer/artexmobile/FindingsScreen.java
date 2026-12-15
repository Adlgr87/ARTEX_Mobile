package com.honer.artexmobile;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FindingsScreen.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/honer/artexmobile/FindingsScreen;", "Landroid/widget/LinearLayout;", "Lcom/honer/artexmobile/Refreshable;", "act", "Lcom/honer/artexmobile/MainActivity;", "<init>", "(Lcom/honer/artexmobile/MainActivity;)V", "scroll", "Landroid/widget/ScrollView;", "wrap", "lastSig", "", "refresh", "", "render", "retest", "f", "Lcom/honer/artexmobile/Finding;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FindingsScreen extends LinearLayout implements Refreshable {
    private final MainActivity act;
    private String lastSig;
    private final ScrollView scroll;
    private final LinearLayout wrap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindingsScreen(MainActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.scroll = new ScrollView(this.act);
        this.wrap = new LinearLayout(this.act);
        this.lastSig = "";
        setOrientation(1);
        this.wrap.setOrientation(1);
        this.wrap.setPadding(UiKt.dp(this.act, 12), UiKt.dp(this.act, 8), UiKt.dp(this.act, 12), UiKt.dp(this.act, 28));
        this.scroll.addView(this.wrap);
        addView(this.scroll, new LinearLayout.LayoutParams(-1, -1));
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence refresh$lambda$0(Finding it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId() + ":" + it.getStatus();
    }

    @Override // com.honer.artexmobile.Refreshable
    public void refresh() {
        String sig = CollectionsKt.joinToString(Db.INSTANCE.allFindings(), "|", "", "", 0, "...", new Function1() { // from class: com.honer.artexmobile.FindingsScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence refresh$lambda$0;
                refresh$lambda$0 = FindingsScreen.refresh$lambda$0((Finding) obj);
                return refresh$lambda$0;
            }
        });
        if (!Intrinsics.areEqual(sig, this.lastSig)) {
            this.lastSig = sig;
            render();
        }
    }

    private final void render() {
        this.wrap.removeAllViews();
        List<Finding> list = Db.INSTANCE.allFindings();
        this.wrap.addView(UiKt.tv$default(this.act, "Hallazgos (" + list.size() + ")", 18.0f, UiKt.getC_TEXT(), true, false, 16, null));
        if (list.isEmpty()) {
            this.wrap.addView(UiKt.tv$default(this.act, "Aún no hay hallazgos. El worker los agrega solo cuando la evidencia los respalda.", 13.0f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 10));
        }
        for (final Finding f : list) {
            LinearLayout b = UiKt.box(this.act);
            b.addView(UiKt.tv$default(this.act, f.getTitle(), 14.5f, UiKt.getC_TEXT(), true, false, 16, null));
            LinearLayout chips = new LinearLayout(this.act);
            chips.setOrientation(0);
            chips.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
            chips.addView(UiKt.chip$default(this.act, f.getSeverity(), UiKt.sevColor(f.getSeverity()), false, null, 12, null));
            chips.addView(UiKt.statusChip(this.act, f.getStatus()), UiKt.lpLeft(this.act, 8));
            chips.addView(UiKt.chip$default(this.act, "POE: " + f.getPoe(), UiKt.getC_ACCENT(), false, null, 12, null), UiKt.lpLeft(this.act, 8));
            b.addView(chips);
            if (!StringsKt.isBlank(f.getNote())) {
                b.addView(UiKt.tv$default(this.act, f.getNote(), 12.5f, UiKt.getC_MUTED(), false, false, 24, null), UiKt.lpTop(this.act, 6));
            }
            final TextView detail = UiKt.tv$default(this.act, "", 12.0f, UiKt.getC_TEXT(), false, true, 8, null);
            detail.setVisibility(8);
            b.addView(detail, UiKt.lpTop(this.act, 8));
            LinearLayout row = new LinearLayout(this.act);
            row.setOrientation(0);
            row.setPadding(0, UiKt.dp(this.act, 8), 0, 0);
            row.addView(UiKt.chip$default(this.act, "Ver evidencia", UiKt.getC_ACCENT(), false, new Function0() { // from class: com.honer.artexmobile.FindingsScreen$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit render$lambda$1;
                    render$lambda$1 = FindingsScreen.render$lambda$1(detail, f);
                    return render$lambda$1;
                }
            }, 4, null));
            row.addView(UiKt.chip$default(this.act, "Retest", UiKt.getC_YELLOW(), false, new Function0() { // from class: com.honer.artexmobile.FindingsScreen$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit render$lambda$2;
                    render$lambda$2 = FindingsScreen.render$lambda$2(FindingsScreen.this, f);
                    return render$lambda$2;
                }
            }, 4, null), UiKt.lpLeft(this.act, 8));
            row.addView(UiKt.chip$default(this.act, "Marcar corregido", UiKt.getC_GREEN(), false, new Function0() { // from class: com.honer.artexmobile.FindingsScreen$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit render$lambda$3;
                    render$lambda$3 = FindingsScreen.render$lambda$3(f, FindingsScreen.this);
                    return render$lambda$3;
                }
            }, 4, null), UiKt.lpLeft(this.act, 8));
            b.addView(row);
            this.wrap.addView(b, UiKt.lpTop(this.act, 10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$1(TextView $detail, Finding $f) {
        String str;
        if ($detail.getVisibility() == 8) {
            Evidence ev = Db.INSTANCE.evidence($f.getEvidenceId());
            if (ev == null) {
                str = "Sin evidencia enlazada";
            } else {
                str = "Petición:\n" + StringsKt.take(ev.getRequest(), 1500) + "\n\nRespuesta:\n" + StringsKt.take(ev.getResponse(), 2500);
            }
            $detail.setText(str);
            $detail.setVisibility(0);
        } else {
            $detail.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$2(FindingsScreen this$0, Finding $f) {
        this$0.retest($f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$3(Finding $f, FindingsScreen this$0) {
        Db.INSTANCE.setFindingStatus($f.getId(), "fixed");
        this$0.lastSig = "";
        this$0.render();
        return Unit.INSTANCE;
    }

    private final void retest(Finding f) {
        if (f.getEvidenceId() <= 0) {
            Toast.makeText(this.act, "Este hallazgo no tiene evidencia para repetir", 0).show();
            return;
        }
        Db.INSTANCE.addIntent(f.getTaskId(), "Retest: " + f.getTitle(), "retest", "{\"evidence_id\":" + f.getEvidenceId() + "}", "approved");
        Db.INSTANCE.addActivity(f.getTaskId(), "retest", "Retest encolado para: " + f.getTitle());
        Db.INSTANCE.setFindingStatus(f.getId(), "retest");
        if (!Engine.INSTANCE.isRunning(f.getTaskId())) {
            this.act.askNotificationPermission();
            Engine engine = Engine.INSTANCE;
            Context applicationContext = this.act.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            engine.start(applicationContext, f.getTaskId());
        }
        Toast.makeText(this.act, "Retest encolado y motor iniciado en la tarea #" + f.getTaskId(), 1).show();
        this.lastSig = "";
        render();
    }
}
