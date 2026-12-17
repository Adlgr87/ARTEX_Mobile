package com.honer.artexmobile;

import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Act {
    private final long id;
    private final String kind;
    private final String message;
    private final long taskId;
    private final long ts;

    public final Act copy(long id, long taskId, String kind, String message, long ts) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        return new Act(id, taskId, kind, message, ts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Act)) {
            return false;
        }
        Act act = (Act) other;
        return this.id == act.id && this.taskId == act.taskId && Intrinsics.areEqual(this.kind, act.kind) && Intrinsics.areEqual(this.message, act.message) && this.ts == act.ts;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.kind.hashCode()) * 31) + this.message.hashCode()) * 31) + Long.hashCode(this.ts);
    }

    public String toString() {
        return "Act(id=" + this.id + ", taskId=" + this.taskId + ", kind=" + this.kind + ", message=" + this.message + ", ts=" + this.ts + ")";
    }

    public Act(long id, long taskId, String kind, String message, long ts) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(message, "message");
        this.id = id;
        this.taskId = taskId;
        this.kind = kind;
        this.message = message;
        this.ts = ts;
    }

    public final long getId() {
        return this.id;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final long getTs() {
        return this.ts;
    }
}
