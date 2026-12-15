package com.honer.artexmobile;

import android.content.Context;
import com.honer.artexmobile.EngineService;
import com.honer.artexmobile.Llm;
import com.honer.artexmobile.Tools;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Engine.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0016H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020 H\u0002J(\u0010(\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u0005H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/honer/artexmobile/Engine;", "", "<init>", "()V", "runningTask", "", "getRunningTask", "()J", "setRunningTask", "(J)V", "appCtx", "Landroid/content/Context;", "runSeq", "Ljava/util/concurrent/atomic/AtomicLong;", "rotIdx", "Ljava/util/concurrent/atomic/AtomicInteger;", "start", "", "ctx", "taskId", "stop", "isRunning", "", "loop", "my", "nextReady", "Lcom/honer/artexmobile/Intent;", "cmdOf", "", "it", "needsApproval", "task", "Lcom/honer/artexmobile/Task;", "pickProfile", "Lcom/honer/artexmobile/LlmProfile;", "worker", "PLAN_SYS", "WORK_SYS", "plan", "Lcom/honer/artexmobile/Engine$PlanRes;", "analyzeResult", "", "out", "evidenceId", "PlanRes", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Engine {
    private static volatile Context appCtx;
    public static final Engine INSTANCE = new Engine();
    private static volatile long runningTask = -1;
    private static final AtomicLong runSeq = new AtomicLong(0);
    private static final AtomicInteger rotIdx = new AtomicInteger(0);
    private static final String PLAN_SYS = "Eres el planner de ARTEX Mobile, plataforma de pentest autónomo autorizado. Trabajas SOLO dentro del scope declarado y pruebas la seguridad de los activos del objetivo. Descompón el objetivo en intents concretos y ejecutables con las herramientas disponibles, sin repetir lo ya hecho. Cada intent debe ser UNA acción. Marca prove_goal=true solo cuando las evidencias demuestren el objetivo. Herramientas: http {method,url,headers,body}; bash {cmd}; tool {name,target,extra} para binarios instalados (nmap, nuclei, sqlmap, curl, whatweb, nikto, dig, whois); dns {host}; tcp {host,port}; retest {evidence_id}. Usa http/dns/tcp para lo que no requiera binarios. Respeta el scope al pie de la letra. Responde SOLO con JSON válido, sin texto extra: {\"prove_goal\": false, \"summary\": \"motivo breve\", \"intents\": [{\"title\": \"nombre corto\", \"tool\": \"http\", \"args\": {\"method\": \"GET\", \"url\": \"https://...\"}, \"reason\": \"por qué\"}]}";
    private static final String WORK_SYS = "Eres el worker de ARTEX. Recibes la salida real de una herramienta de pentest. Extrae SOLO observaciones verificables, sin inventar. Responde SOLO con JSON válido: {\"facts\": [\"hecho observable\"], \"assets\": [{\"type\": \"domain|url|ip|service\", \"value\": \"...\"}], \"findings\": [{\"title\": \"...\", \"severity\": \"info|low|medium|high|critical\", \"poe\": \"demostrado|indicio|teorico\", \"note\": \"qué prueba y qué no\"}]}. Si la salida no prueba una vulnerabilidad, no agregues findings.";

    private Engine() {
    }

    public final long getRunningTask() {
        return runningTask;
    }

    public final void setRunningTask(long j) {
        runningTask = j;
    }

    /* compiled from: Engine.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J!\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R)\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/honer/artexmobile/Engine$PlanRes;", "", "proveGoal", "", "summary", "", "intents", "", "Lkotlin/Triple;", "tokens", "", "<init>", "(ZLjava/lang/String;Ljava/util/List;I)V", "getProveGoal", "()Z", "getSummary", "()Ljava/lang/String;", "getIntents", "()Ljava/util/List;", "getTokens", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PlanRes {
        private final List<Triple<String, String, String>> intents;
        private final boolean proveGoal;
        private final String summary;
        private final int tokens;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlanRes copy$default(PlanRes planRes, boolean z, String str, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = planRes.proveGoal;
            }
            if ((i2 & 2) != 0) {
                str = planRes.summary;
            }
            if ((i2 & 4) != 0) {
                list = planRes.intents;
            }
            if ((i2 & 8) != 0) {
                i = planRes.tokens;
            }
            return planRes.copy(z, str, list, i);
        }

        public final List<Triple<String, String, String>> component3() {
            return this.intents;
        }

        public final PlanRes copy(boolean proveGoal, String summary, List<Triple<String, String, String>> intents, int tokens) {
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(intents, "intents");
            return new PlanRes(proveGoal, summary, intents, tokens);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlanRes)) {
                return false;
            }
            PlanRes planRes = (PlanRes) other;
            return this.proveGoal == planRes.proveGoal && Intrinsics.areEqual(this.summary, planRes.summary) && Intrinsics.areEqual(this.intents, planRes.intents) && this.tokens == planRes.tokens;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.proveGoal) * 31) + this.summary.hashCode()) * 31) + this.intents.hashCode()) * 31) + Integer.hashCode(this.tokens);
        }

        public String toString() {
            return "PlanRes(proveGoal=" + this.proveGoal + ", summary=" + this.summary + ", intents=" + this.intents + ", tokens=" + this.tokens + ")";
        }

        public PlanRes(boolean proveGoal, String summary, List<Triple<String, String, String>> intents, int tokens) {
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(intents, "intents");
            this.proveGoal = proveGoal;
            this.summary = summary;
            this.intents = intents;
            this.tokens = tokens;
        }

        public final List<Triple<String, String, String>> getIntents() {
            return this.intents;
        }

        public final boolean getProveGoal() {
            return this.proveGoal;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final int getTokens() {
            return this.tokens;
        }
    }

    public final void start(Context ctx, final long taskId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Context app = ctx.getApplicationContext();
        appCtx = app;
        final long my = runSeq.incrementAndGet();
        runningTask = taskId;
        EngineService.Companion companion = EngineService.INSTANCE;
        Intrinsics.checkNotNull(app);
        companion.start(app, "Tarea #" + taskId + " en curso");
        Thread t = new Thread(new Runnable() { // from class: com.honer.artexmobile.Engine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Engine.start$lambda$0(app, taskId, my);
            }
        }, "artex-engine-" + taskId);
        t.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(Context $app, long $taskId, long $my) {
        Engine engine = INSTANCE;
        Intrinsics.checkNotNull($app);
        engine.loop($app, $taskId, $my);
    }

    public final void stop() {
        runSeq.incrementAndGet();
        runningTask = -1L;
        Context it = appCtx;
        if (it != null) {
            EngineService.INSTANCE.stop(it);
        }
    }

    public final boolean isRunning(long taskId) {
        return runningTask == taskId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0418, code lost:
    
        com.honer.artexmobile.Db.INSTANCE.addActivity(r7, r11, "Todos los intents propuestos ya existían");
        com.honer.artexmobile.Db.INSTANCE.setTaskStatus(r7, "blocked");
        r4 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x048b, code lost:
    
        com.honer.artexmobile.Db.INSTANCE.addActivity(r6, "budget", "Presupuesto agotado (turnos " + r5.getUsedTurns() + "/" + r5.getBudgetTurns() + ", tokens " + r5.getUsedTokens() + "/" + r5.getBudgetTokens() + ")");
        com.honer.artexmobile.Db.INSTANCE.setTaskStatus(r6, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        com.honer.artexmobile.Db.setIntentStatus$default(com.honer.artexmobile.Db.INSTANCE, r0.getId(), "waiting_approval", null, 4, null);
        com.honer.artexmobile.Db.INSTANCE.addActivity(r14, "gate", "Aprobación requerida: " + r0.getTool() + " · " + com.honer.artexmobile.ToolsKt.m177short(r7.cmdOf(r0), 200));
        com.honer.artexmobile.Db.INSTANCE.setTaskStatus(r14, "waiting_approval");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d3, code lost:
    
        r4 = r8;
        r22 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0539  */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void loop(Context ctx, long taskId, long my) {
        final Context app = ctx;
        Db.INSTANCE.setTaskStatus(taskId, "running");
        try {
            while (my == runSeq.get()) {
                Task task = Db.INSTANCE.task(taskId);
                if (task == null) {
                    break;
                }
                if ("done".equals(task.getStatus()) || "stopped".equals(task.getStatus())) {
                    break;
                }
                if (task.getUsedTurns() >= task.getBudgetTurns()
                        || task.getUsedTokens() >= task.getBudgetTokens()) {
                    Db.INSTANCE.addActivity(taskId, "budget", "Presupuesto agotado (turnos "
                            + task.getUsedTurns() + "/" + task.getBudgetTurns() + ", tokens "
                            + task.getUsedTokens() + "/" + task.getBudgetTokens() + ")");
                    Db.INSTANCE.setTaskStatus(taskId, "done");
                    break;
                }

                Intent ready = nextReady(taskId);
                if (ready != null) {
                    if ("new".equals(ready.getStatus()) && needsApproval(task, ready)) {
                        Db.setIntentStatus$default(Db.INSTANCE, ready.getId(), "waiting_approval", null, 4, null);
                        Db.INSTANCE.addActivity(taskId, "gate", "Aprobación requerida: " + ready.getTool()
                                + " · " + ToolsKt.m177short(cmdOf(ready), 200));
                        Db.INSTANCE.setTaskStatus(taskId, "waiting_approval");
                        break;
                    }
                    Db.setIntentStatus$default(Db.INSTANCE, ready.getId(), "running", null, 4, null);
                    Db.INSTANCE.addActivity(taskId, "worker", "Ejecutando [" + ready.getTool() + "] " + ready.getTitle());

                    Tools.ExecResult res;
                    try {
                        res = Tools.INSTANCE.execute(app, task, ready);
                    } catch (Exception e) {
                        res = new Tools.ExecResult("Error: " + e.getMessage(), -1L, false);
                    }
                    String out = StringsKt.isBlank(res.getOutput()) ? "(sin salida)" : res.getOutput();
                    Db.INSTANCE.setIntentStatus(ready.getId(), "done", out);
                    Db.INSTANCE.incTurns(taskId);
                    Db.INSTANCE.addActivity(taskId, "worker", "[" + ready.getTool() + "] " + ready.getTitle()
                            + ": " + (res.getOk() ? "ok" : "sin éxito") + " (" + out.length() + " chars)");
                    EngineService.INSTANCE.start(app, "Tarea #" + taskId + " · turno "
                            + (task.getUsedTurns() + 1) + "/" + task.getBudgetTurns());
                    int tokens = analyzeResult(task, ready, out, res.getEvidenceId());
                    Db.INSTANCE.addTokens(taskId, tokens);
                } else {
                    PlanRes planned = plan(task);
                    if (planned == null) {
                        Db.INSTANCE.addActivity(taskId, "llm",
                                "No hay perfil LLM activo o la llamada falló. Configura Ajustes → LLM.");
                        Db.INSTANCE.setTaskStatus(taskId, "blocked");
                        break;
                    }
                    Db.INSTANCE.addTokens(taskId, planned.getTokens());
                    Db.INSTANCE.incTurns(taskId);
                    if (planned.getProveGoal()) {
                        Db.INSTANCE.addActivity(taskId, "planner", "Objetivo demostrado: " + planned.getSummary());
                        Db.INSTANCE.setTaskStatus(taskId, "done");
                        break;
                    }
                    if (planned.getIntents().isEmpty()) {
                        Db.INSTANCE.addActivity(taskId, "planner",
                                "El planner no propuso nuevos intents: " + planned.getSummary());
                        Db.INSTANCE.setTaskStatus(taskId, "blocked");
                        break;
                    }
                    List<Intent> existing = Db.INSTANCE.intents(taskId);
                    int added = 0;
                    for (Triple<String, String, String> tri : planned.getIntents()) {
                        boolean seen = false;
                        for (Intent it : existing) {
                            if (Intrinsics.areEqual(it.getTitle(), tri.getFirst())
                                    && Intrinsics.areEqual(it.getTool(), tri.getSecond())
                                    && Intrinsics.areEqual(it.getArgs(), tri.getThird())) {
                                seen = true;
                                break;
                            }
                        }
                        if (!seen) {
                            Db.addIntent$default(Db.INSTANCE, taskId, tri.getFirst(), tri.getSecond(),
                                    tri.getThird(), null, 16, null);
                            Db.INSTANCE.addActivity(taskId, "planner",
                                    "Nuevo intent: " + tri.getFirst() + " (" + tri.getSecond() + ")");
                            added++;
                        }
                    }
                    if (added == 0) {
                        Db.INSTANCE.addActivity(taskId, "planner", "Todos los intents propuestos ya existían");
                        Db.INSTANCE.setTaskStatus(taskId, "blocked");
                        break;
                    }
                    Task fresh = Db.INSTANCE.task(taskId);
                    EngineService.INSTANCE.start(app, "Tarea #" + taskId + " · planificando (turno "
                            + (fresh != null ? fresh.getUsedTurns() : 0) + "/" + task.getBudgetTurns() + ")");
                }
            }
        } catch (Exception e) {
            Db.INSTANCE.addActivity(taskId, "error", "Motor: " + e.getMessage());
        }
        if (my != runSeq.get()) {
            return;
        }
        runningTask = -1L;
        EngineService.INSTANCE.stop(app);
    }

    private final Intent nextReady(long taskId) {
        Object obj;
        Object element$iv;
        Object element$iv2;
        Iterable list = Db.INSTANCE.intents(taskId);
        Iterable $this$firstOrNull$iv = list;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            if (Intrinsics.areEqual(((Intent) element$iv).getStatus(), "approved")) {
                break;
            }
        }
        Intent intent = (Intent) element$iv;
        if (intent != null) {
            return intent;
        }
        Iterable $this$firstOrNull$iv2 = list;
        Iterator it2 = $this$firstOrNull$iv2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it2.next();
            Intent it3 = (Intent) element$iv2;
            if (Intrinsics.areEqual(it3.getStatus(), "new") && !Intrinsics.areEqual(it3.getTool(), "retest")) {
                break;
            }
        }
        Intent intent2 = (Intent) element$iv2;
        if (intent2 != null) {
            return intent2;
        }
        Iterable $this$firstOrNull$iv3 = list;
        Iterator it4 = $this$firstOrNull$iv3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object element$iv3 = it4.next();
            if (Intrinsics.areEqual(((Intent) element$iv3).getStatus(), "new")) {
                obj = element$iv3;
                break;
            }
        }
        return (Intent) obj;
    }

    private final String cmdOf(Intent it) {
        String args;
        try {
            JSONObject o = new JSONObject(it.getArgs());
            String tool = it.getTool();
            if (Intrinsics.areEqual(tool, "bash")) {
                args = o.optString("cmd", it.getArgs());
            } else if (Intrinsics.areEqual(tool, "tool")) {
                args = o.optString("name", "") + " " + o.optString("target", "") + " " + o.optString("extra", "");
            } else {
                args = it.getArgs();
            }
            return args;
        } catch (Exception e) {
            return it.getArgs();
        }
    }

    private final boolean needsApproval(Task task, Intent it) {
        if ((!Intrinsics.areEqual(it.getTool(), "bash") && !Intrinsics.areEqual(it.getTool(), "tool")) || task.getTurbo() || !task.getGate()) {
            return false;
        }
        String cmd = cmdOf(it);
        Iterable $this$map$iv = StringsKt.split((CharSequence) Db.INSTANCE.setting("allowlist", ""), new String[]{"\n"}, false, 0);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List<String> rules = (List) destination$iv$iv2;
        for (String r : rules) {
            if (new Regex(r).containsMatchIn(cmd)) {
                return false;
            }
        }
        return true;
    }

    private final LlmProfile pickProfile(Task task, boolean worker) {
        List<LlmProfile> list = Db.INSTANCE.profiles();
        if (list.isEmpty()) {
            return null;
        }
        long activeId = Db.INSTANCE.activeProfileId();
        LlmProfile active = null;
        for (LlmProfile p : list) {
            if (p.getId() == activeId) {
                active = p;
                break;
            }
        }
        if (active == null) {
            active = list.get(0);
        }
        if (!worker || list.size() == 1) {
            return active;
        }
        if (task.getRotate()) {
            int i = Math.abs(rotIdx.getAndIncrement()) % list.size();
            return list.get(i);
        }
        return active;
    }

    private final PlanRes plan(Task task) {
        JSONObject p;
        List facts;
        List findings;
        List assets;
        LlmProfile prof;
        String str;
        LlmProfile prof2 = pickProfile(task, false);
        if (prof2 == null) {
            return null;
        }
        Iterable $this$map$iv = Db.INSTANCE.facts(task.getId(), 40);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(ToolsKt.m177short(((Fact) item$iv$iv).getText(), 500));
        }
        List facts2 = (List) destination$iv$iv;
        Iterable $this$map$iv2 = CollectionsKt.take(Db.INSTANCE.findings(task.getId()), 20);
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Finding it = (Finding) item$iv$iv2;
            Iterable $this$map$iv3 = $this$map$iv2;
            destination$iv$iv2.add("[" + it.getSeverity() + "/" + it.getPoe() + "] " + it.getTitle() + " (" + it.getStatus() + ")");
            $this$map$iv2 = $this$map$iv3;
            $i$f$map = $i$f$map;
        }
        List findings2 = (List) destination$iv$iv2;
        Iterable $this$map$iv4 = CollectionsKt.take(Db.INSTANCE.assets(task.getId()), 40);
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv3 : $this$map$iv4) {
            destination$iv$iv3.add(((Asset) item$iv$iv3).getValue());
        }
        List assets2 = (List) destination$iv$iv3;
        Iterable $this$map$iv5 = CollectionsKt.takeLast(Db.INSTANCE.intents(task.getId()), 40);
        int $i$f$map2 = 0;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv5;
        int $i$f$mapTo = 0;
        for (Iterator it2 = $this$mapTo$iv$iv.iterator(); it2.hasNext(); it2 = it2) {
            Object item$iv$iv4 = it2.next();
            Intent it3 = (Intent) item$iv$iv4;
            Iterable $this$map$iv6 = $this$map$iv5;
            int $i$f$map3 = $i$f$map2;
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            int $i$f$mapTo2 = $i$f$mapTo;
            destination$iv$iv4.add("#" + it3.getId() + " [" + it3.getStatus() + "] " + it3.getTitle() + " | " + it3.getTool() + " | " + ToolsKt.m177short(it3.getArgs(), 200) + " => " + ToolsKt.m177short(it3.getResult(), 250));
            $this$map$iv5 = $this$map$iv6;
            $i$f$map2 = $i$f$map3;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            $i$f$mapTo = $i$f$mapTo2;
        }
        List intents = (List) destination$iv$iv4;
        String jSONObject;
        try {
            JSONObject o = new JSONObject();
            o.put("goal", task.getGoal());
            o.put("scope", task.getScope());
            o.put("tokens_left", task.getBudgetTokens() - task.getUsedTokens());
            o.put("turns_left", task.getBudgetTurns() - task.getUsedTurns());
            o.put("facts", new JSONArray((Collection) facts2));
            o.put("findings", new JSONArray((Collection) findings2));
            o.put("assets", new JSONArray((Collection) assets2));
            o.put("intents", new JSONArray((Collection) intents));
            jSONObject = o.toString();
        } catch (Exception e) {
            return null;
        }
        Llm llm = Llm.INSTANCE;
        String str2 = PLAN_SYS;
        Llm.R r = Llm.chat$default(llm, prof2, str2, jSONObject, 1200, 0.0d, 16, null);
        if (!r.getOk()) {
            Db.INSTANCE.addActivity(task.getId(), "llm", "Planner (" + prof2.getName() + "): " + r.getError());
            return null;
        }
        String js = Llm.INSTANCE.extractJson(r.getContent());
        if (js == null) {
            return new PlanRes(false, "respuesta no JSON", CollectionsKt.emptyList(), r.getTokens());
        }
        try {
            JSONObject p2 = new JSONObject(js);
            boolean prove = p2.optBoolean("prove_goal", false);
            String summary = p2.optString("summary", "");
            ArrayList list = new ArrayList();
            JSONArray arr = p2.optJSONArray("intents");
            if (arr != null) {
                int i = 0;
                int min = Math.min(arr.length(), 3);
                while (i < min) {
                    JSONObject it4 = arr.optJSONObject(i);
                    if (it4 == null) {
                        p = p2;
                        facts = facts2;
                        findings = findings2;
                        assets = assets2;
                        prof = prof2;
                    } else {
                        p = p2;
                        facts = facts2;
                        String optString = it4.optString("title", "intent");
                        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                        String obj = StringsKt.trim((CharSequence) optString).toString();
                        if (StringsKt.isBlank(obj)) {
                            obj = "intent";
                        }
                        String title = obj;
                        findings = findings2;
                        assets = assets2;
                        String optString2 = it4.optString("tool", "http");
                        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                        String tool = StringsKt.trim((CharSequence) optString2).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(tool, "toLowerCase(...)");
                        JSONObject argsObj = it4.optJSONObject("args");
                        if (argsObj != null) {
                            str = argsObj.toString();
                            prof = prof2;
                        } else if (it4.has("cmd")) {
                            prof = prof2;
                            str = new JSONObject().put("cmd", it4.optString("cmd")).toString();
                        } else {
                            prof = prof2;
                            str = "{}";
                        }
                        Intrinsics.checkNotNull(str);
                        String argsStr = str;
                        list.add(new Triple(title, tool, argsStr));
                    }
                    i++;
                    p2 = p;
                    facts2 = facts;
                    findings2 = findings;
                    assets2 = assets;
                    prof2 = prof;
                }
            }
            Intrinsics.checkNotNull(summary);
            return new PlanRes(prove, summary, list, r.getTokens());
        } catch (Exception e) {
            return new PlanRes(false, "JSON inválido", CollectionsKt.emptyList(), r.getTokens());
        }
    }

    private final int analyzeResult(Task task, Intent it, String out, long evidenceId) {
        JSONArray fs;
        int i;
        JSONArray assets = null;
        LlmProfile prof;
        String js;
        boolean z = true;
        LlmProfile prof2 = pickProfile(task, true);
        if (prof2 == null) {
            return 0;
        }
        String usr = "Objetivo: " + task.getGoal() + "\nScope: " + task.getScope() + "\nIntent: " + it.getTitle() + "\nHerramienta: " + it.getTool() + "\nArgumentos: " + it.getArgs() + "\n\nSalida real de la herramienta:\n" + StringsKt.take(out, 6000);
        Llm.R r = Llm.chat$default(Llm.INSTANCE, prof2, WORK_SYS, usr, 900, 0.0d, 16, null);
        if (!r.getOk()) {
            Db.INSTANCE.addActivity(task.getId(), "llm", "Worker (" + prof2.getName() + "): " + r.getError());
            return r.getTokens();
        }
        String js2 = Llm.INSTANCE.extractJson(r.getContent());
        if (js2 == null) {
            return r.getTokens();
        }
        try {
            JSONObject j = new JSONObject(js2);
            JSONArray facts = j.optJSONArray("facts");
            if (facts != null) {
                int k = 0;
                try {
                    int length = facts.length();
                    while (k < length) {
                        String optString = facts.optString(k, "");
                        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                        String f = StringsKt.trim((CharSequence) optString).toString();
                        if (StringsKt.isBlank(f) ^ z) {
                            Db.INSTANCE.addFact(task.getId(), f);
                        }
                        k++;
                        z = true;
                    }
                } catch (Exception e) {
                }
            }
            JSONArray assets2 = j.optJSONArray("assets");
            if (assets2 != null) {
                int k2 = 0;
                int length2 = assets2.length();
                while (k2 < length2) {
                    JSONObject a = assets2.optJSONObject(k2);
                    if (a == null) {
                        assets = assets2;
                        prof = prof2;
                        js = js2;
                    } else {
                        String optString2 = a.optString("value", "");
                        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                        String v = StringsKt.trim((CharSequence) optString2).toString();
                        if (!(!StringsKt.isBlank(v))) {
                            assets = assets2;
                            prof = prof2;
                            js = js2;
                        } else {
                            Db db = Db.INSTANCE;
                            prof = prof2;
                            js = js2;
                            try {
                                long id = task.getId();
                                assets = assets2;
                                String optString3 = a.optString("type", "asset");
                                Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
                                db.addAsset(id, optString3, v);
                                Db.INSTANCE.markAssetTested(task.getId(), v);
                            } catch (Exception e2) {
                            }
                        }
                    }
                    k2++;
                    prof2 = prof;
                    js2 = js;
                    assets2 = assets;
                }
            }
            JSONArray fs2 = j.optJSONArray("findings");
            if (fs2 != null) {
                int k3 = 0;
                int length3 = fs2.length();
                while (k3 < length3) {
                    JSONObject f2 = fs2.optJSONObject(k3);
                    if (f2 == null) {
                        fs = fs2;
                        i = length3;
                    } else {
                        String optString4 = f2.optString("title", "");
                        Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                        String title = StringsKt.trim((CharSequence) optString4).toString();
                        if (StringsKt.isBlank(title)) {
                            fs = fs2;
                            i = length3;
                        } else {
                            Db db2 = Db.INSTANCE;
                            long id2 = task.getId();
                            String optString5 = f2.optString("severity", "info");
                            Intrinsics.checkNotNullExpressionValue(optString5, "optString(...)");
                            String optString6 = f2.optString("poe", "indicio");
                            Intrinsics.checkNotNullExpressionValue(optString6, "optString(...)");
                            String optString7 = f2.optString("note", "");
                            Intrinsics.checkNotNullExpressionValue(optString7, "optString(...)");
                            db2.addFinding(id2, title, optString5, optString6, optString7, evidenceId);
                            fs = fs2;
                            i = length3;
                            Db.INSTANCE.addActivity(task.getId(), "finding", "Hallazgo: " + title);
                        }
                    }
                    k3++;
                    fs2 = fs;
                    length3 = i;
                }
            }
        } catch (Exception e3) {
        }
        return r.getTokens();
    }
}
