package com.honer.artexmobile;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Db.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\rHÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00065"}, d2 = {"Lcom/honer/artexmobile/Task;", "", "id", "", "goal", "", "scope", NotificationCompat.CATEGORY_STATUS, "turbo", "", "gate", "rotate", "budgetTokens", "", "budgetTurns", "usedTokens", "usedTurns", "created", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZIIIIJ)V", "getId", "()J", "getGoal", "()Ljava/lang/String;", "getScope", "getStatus", "getTurbo", "()Z", "getGate", "getRotate", "getBudgetTokens", "()I", "getBudgetTurns", "getUsedTokens", "getUsedTurns", "getCreated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Task {
    private final int budgetTokens;
    private final int budgetTurns;
    private final long created;
    private final boolean gate;
    private final String goal;
    private final long id;
    private final boolean rotate;
    private final String scope;
    private final String status;
    private final boolean turbo;
    private final int usedTokens;
    private final int usedTurns;

    public final Task copy(long id, String goal, String scope, String status, boolean turbo, boolean gate, boolean rotate, int budgetTokens, int budgetTurns, int usedTokens, int usedTurns, long created) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Task(id, goal, scope, status, turbo, gate, rotate, budgetTokens, budgetTurns, usedTokens, usedTurns, created);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Task)) {
            return false;
        }
        Task task = (Task) other;
        return this.id == task.id && Intrinsics.areEqual(this.goal, task.goal) && Intrinsics.areEqual(this.scope, task.scope) && Intrinsics.areEqual(this.status, task.status) && this.turbo == task.turbo && this.gate == task.gate && this.rotate == task.rotate && this.budgetTokens == task.budgetTokens && this.budgetTurns == task.budgetTurns && this.usedTokens == task.usedTokens && this.usedTurns == task.usedTurns && this.created == task.created;
    }

    public int hashCode() {
        return (((((((((((((((((((((Long.hashCode(this.id) * 31) + this.goal.hashCode()) * 31) + this.scope.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.turbo)) * 31) + Boolean.hashCode(this.gate)) * 31) + Boolean.hashCode(this.rotate)) * 31) + Integer.hashCode(this.budgetTokens)) * 31) + Integer.hashCode(this.budgetTurns)) * 31) + Integer.hashCode(this.usedTokens)) * 31) + Integer.hashCode(this.usedTurns)) * 31) + Long.hashCode(this.created);
    }

    public String toString() {
        return "Task(id=" + this.id + ", goal=" + this.goal + ", scope=" + this.scope + ", status=" + this.status + ", turbo=" + this.turbo + ", gate=" + this.gate + ", rotate=" + this.rotate + ", budgetTokens=" + this.budgetTokens + ", budgetTurns=" + this.budgetTurns + ", usedTokens=" + this.usedTokens + ", usedTurns=" + this.usedTurns + ", created=" + this.created + ")";
    }

    public Task(long id, String goal, String scope, String status, boolean turbo, boolean gate, boolean rotate, int budgetTokens, int budgetTurns, int usedTokens, int usedTurns, long created) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.goal = goal;
        this.scope = scope;
        this.status = status;
        this.turbo = turbo;
        this.gate = gate;
        this.rotate = rotate;
        this.budgetTokens = budgetTokens;
        this.budgetTurns = budgetTurns;
        this.usedTokens = usedTokens;
        this.usedTurns = usedTurns;
        this.created = created;
    }

    public final int getBudgetTokens() {
        return this.budgetTokens;
    }

    public final int getBudgetTurns() {
        return this.budgetTurns;
    }

    public final long getCreated() {
        return this.created;
    }

    public final boolean getGate() {
        return this.gate;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getId() {
        return this.id;
    }

    public final boolean getRotate() {
        return this.rotate;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getTurbo() {
        return this.turbo;
    }

    public final int getUsedTokens() {
        return this.usedTokens;
    }

    public final int getUsedTurns() {
        return this.usedTurns;
    }
}
