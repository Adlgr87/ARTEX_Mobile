package com.honer.artexmobile;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: GraphScreen.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002JH\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u001eJ\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0014J@\u0010%\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\r0\tj\b\u0012\u0004\u0012\u00020\r`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\tj\b\u0012\u0004\u0012\u00020\u000f`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\tj\b\u0012\u0004\u0012\u00020\u0011`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/honer/artexmobile/GraphView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "goalLabel", "", "intents", "Ljava/util/ArrayList;", "Lcom/honer/artexmobile/Intent;", "Lkotlin/collections/ArrayList;", "facts", "Lcom/honer/artexmobile/Fact;", "findings", "Lcom/honer/artexmobile/Finding;", "assets", "Lcom/honer/artexmobile/Asset;", "pLine", "Landroid/graphics/Paint;", "pFill", "pText", "dpx", "", "v", "setData", "", "t", "Lcom/honer/artexmobile/Task;", "i", "", "f", "fi", "a", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawNode", "x", "y", "w", "h", "text", "color", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GraphView extends View {
    private final ArrayList<Asset> assets;
    private final ArrayList<Fact> facts;
    private final ArrayList<Finding> findings;
    private String goalLabel;
    private final ArrayList<Intent> intents;
    private final Paint pFill;
    private final Paint pLine;
    private final Paint pText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.goalLabel = "";
        this.intents = new ArrayList<>();
        this.facts = new ArrayList<>();
        this.findings = new ArrayList<>();
        this.assets = new ArrayList<>();
        this.pLine = new Paint(1);
        this.pFill = new Paint(1);
        this.pText = new Paint(1);
        this.pLine.setStyle(Paint.Style.STROKE);
        this.pLine.setStrokeWidth(dpx(1.5f));
        this.pLine.setColor(Color.parseColor("#2B3752"));
        this.pText.setColor(UiKt.getC_TEXT());
        this.pText.setTextSize(dpx(11.0f));
        setBackgroundColor(UiKt.getC_BG());
    }

    private final float dpx(float v) {
        return getContext().getResources().getDisplayMetrics().density * v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0043, code lost:
    
        if (r0 == null) goto L6;
     */
    public final void setData(Task t, List<Intent> i, List<Fact> f, List<Finding> fi, List<Asset> a) {
        String str;
        Intrinsics.checkNotNullParameter(i, "i");
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(fi, "fi");
        Intrinsics.checkNotNullParameter(a, "a");
        str = t != null ? "#" + t.getId() + " " + ToolsKt.m177short(t.getGoal(), 30) : "";
        this.goalLabel = str;
        this.intents.clear();
        this.intents.addAll(CollectionsKt.takeLast(i, 5));
        this.facts.clear();
        this.facts.addAll(CollectionsKt.takeLast(f, 5));
        this.findings.clear();
        this.findings.addAll(CollectionsKt.take(fi, 5));
        this.assets.clear();
        this.assets.addAll(CollectionsKt.take(a, 24));
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float w = getWidth();
        float h = getHeight();
        if (w > 0.0f && h > 0.0f) {
            float pad = dpx(12.0f);
            float gap = dpx(8.0f);
            float f = 2;
            float colW = ((w - (pad * f)) - (3 * gap)) / 4.0f;
            float top = dpx(18.0f);
            this.pText.setTextSize(dpx(11.0f));
            this.pText.setColor(UiKt.getC_MUTED());
            List labels = CollectionsKt.listOf((Object[]) new String[]{"GOAL", "INTENTS", "FACTS", "FINDINGS"});
            int c = 0;
            for (int i = 4; c < i; i = 4) {
                canvas.drawText((String) labels.get(c), (c * (colW + gap)) + pad, top, this.pText);
                c++;
            }
            float nodeTop = top + dpx(14.0f);
            float nodeH = dpx(34.0f);
            float nodeGap = dpx(6.0f);
            if (StringsKt.isBlank(this.goalLabel)) {
                canvas.drawText("Sin datos de tarea", pad, nodeTop + dpx(30.0f), this.pText);
                return;
            }
            drawNode(canvas, pad, nodeTop, colW, nodeH, this.goalLabel, UiKt.getC_ACCENT());
            List[] listArr = new List[3];
            Iterable $this$map$iv = this.intents;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Intent it = (Intent) item$iv$iv;
                destination$iv$iv.add(it.getTitle());
            }
            listArr[0] = (List) destination$iv$iv;
            Iterable $this$map$iv2 = this.facts;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Fact it2 = (Fact) item$iv$iv2;
                destination$iv$iv2.add(it2.getText());
            }
            listArr[1] = (List) destination$iv$iv2;
            Iterable $this$map$iv3 = this.findings;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                Finding it3 = (Finding) item$iv$iv3;
                destination$iv$iv3.add(it3.getTitle());
            }
            listArr[2] = (List) destination$iv$iv3;
            List cols = CollectionsKt.listOf((Object[]) listArr);
            Integer[] numArr = new Integer[3];
            numArr[0] = Integer.valueOf(UiKt.getC_ACCENT());
            numArr[1] = Integer.valueOf(UiKt.getC_GREEN());
            numArr[2] = Integer.valueOf(this.findings.isEmpty() ? UiKt.getC_MUTED() : UiKt.getC_YELLOW());
            List colors = CollectionsKt.listOf((Object[]) numArr);
            int c2 = 0;
            while (true) {
                char c3 = 3;
                if (c2 >= 3) {
                    break;
                }
                float cx = pad + ((c2 + 1) * (colW + gap));
                List items = (List) cols.get(c2);
                int size = items.size();
                int r = 0;
                while (r < size) {
                    float y = nodeTop + (r * (nodeH + nodeGap));
                    if (y + nodeH <= 0.68f * h) {
                        float w2 = w;
                        int r2 = r;
                        int i2 = size;
                        List items2 = items;
                        char c4 = c3;
                        int c5 = c2;
                        List colors2 = colors;
                        drawNode(canvas, cx, y, colW, nodeH, (String) items.get(r), ((Number) colors.get(c2)).intValue());
                        if (c5 == 0) {
                            canvas.drawLine(pad + colW, nodeTop + (nodeH / f), cx, y + (nodeH / f), this.pLine);
                        } else if (r2 < ((List) cols.get(c5 - 1)).size()) {
                            float px = pad + (c5 * (colW + gap));
                            float py = nodeTop + (r2 * (nodeH + nodeGap));
                            canvas.drawLine(px + colW, py + (nodeH / f), cx, y + (nodeH / f), this.pLine);
                        }
                        r = r2 + 1;
                        c2 = c5;
                        colors = colors2;
                        w = w2;
                        size = i2;
                        items = items2;
                        c3 = c4;
                    }
                }
                c2++;
                colors = colors;
                w = w;
            }
            float w3 = w;
            float bw = 0.7f * h;
            this.pText.setTextSize(dpx(11.0f));
            this.pText.setColor(UiKt.getC_MUTED());
            canvas.drawText("ACTIVOS · verde = probado · gris = sin probar", pad, bw, this.pText);
            float boxH = dpx(24.0f);
            float boxGap = dpx(5.0f);
            float x = pad;
            float y2 = dpx(10.0f) + bw;
            this.pText.setTextSize(dpx(10.0f));
            if (this.assets.isEmpty()) {
                canvas.drawText("sin activos descubiertos", pad, y2 + boxH, this.pText);
                return;
            }
            Iterator<Asset> it4 = this.assets.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                Asset next = it4.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Asset a = next;
                String label = ToolsKt.m177short(a.getValue(), 26);
                float ay = bw;
                float bw2 = Math.min(this.pText.measureText(label) + dpx(16.0f), w3 - (pad * f));
                if (x + bw2 > w3 - pad) {
                    x = pad;
                    y2 += boxH + boxGap;
                }
                Iterator<Asset> it5 = it4;
                if (y2 + boxH > h - dpx(4.0f)) {
                    break;
                }
                this.pFill.setColor(Color.parseColor(a.getTested() ? "#123A2E" : "#1B2338"));
                float h2 = h;
                float pad2 = pad;
                canvas.drawRoundRect(new RectF(x, y2, x + bw2, y2 + boxH), dpx(6.0f), dpx(6.0f), this.pFill);
                this.pLine.setColor(a.getTested() ? UiKt.getC_GREEN() : Color.parseColor("#33415C"));
                canvas.drawRoundRect(new RectF(x, y2, x + bw2, y2 + boxH), dpx(6.0f), dpx(6.0f), this.pLine);
                this.pText.setColor(UiKt.getC_TEXT());
                canvas.drawText(label, dpx(7.0f) + x, (y2 + boxH) - dpx(7.0f), this.pText);
                x += bw2 + boxGap;
                bw = ay;
                it4 = it5;
                h = h2;
                pad = pad2;
            }
            this.pText.setTextSize(dpx(11.0f));
        }
    }

    private final void drawNode(Canvas canvas, float x, float y, float w, float h, String text, int color) {
        this.pFill.setColor(Color.parseColor("#141D31"));
        canvas.drawRoundRect(new RectF(x, y, x + w, y + h), dpx(8.0f), dpx(8.0f), this.pFill);
        this.pLine.setColor(color);
        canvas.drawRoundRect(new RectF(x, y, x + w, y + h), dpx(8.0f), dpx(8.0f), this.pLine);
        this.pText.setColor(UiKt.getC_TEXT());
        String label = ToolsKt.m177short(text, 30);
        while (this.pText.measureText(label) > w - dpx(8.0f) && label.length() > 4) {
            label = StringsKt.dropLast(label, 2) + "…";
        }
        canvas.drawText(label, dpx(5.0f) + x, (h / 2) + y + (this.pText.getTextSize() / 3), this.pText);
    }
}
