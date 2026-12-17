package com.honer.artexmobile;

import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Fact {
    private final long created;
    private final long id;
    private final long taskId;
    private final String text;

    public final Fact copy(long id, long taskId, String text, long created) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Fact(id, taskId, text, created);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fact)) {
            return false;
        }
        Fact fact = (Fact) other;
        return this.id == fact.id && this.taskId == fact.taskId && Intrinsics.areEqual(this.text, fact.text) && this.created == fact.created;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.created);
    }

    public String toString() {
        return "Fact(id=" + this.id + ", taskId=" + this.taskId + ", text=" + this.text + ", created=" + this.created + ")";
    }

    public Fact(long id, long taskId, String text, long created) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.taskId = taskId;
        this.text = text;
        this.created = created;
    }

    public final long getCreated() {
        return this.created;
    }

    public final long getId() {
        return this.id;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getText() {
        return this.text;
    }
}
