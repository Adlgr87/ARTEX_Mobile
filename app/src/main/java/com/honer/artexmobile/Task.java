package com.honer.artexmobile;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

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
