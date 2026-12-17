package com.honer.artexmobile;

import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Asset {
    private final long id;
    private final long taskId;
    private final boolean tested;
    private final String type;
    private final String value;

    public final Asset copy(long id, long taskId, String type, String value, boolean tested) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Asset(id, taskId, type, value, tested);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Asset)) {
            return false;
        }
        Asset asset = (Asset) other;
        return this.id == asset.id && this.taskId == asset.taskId && Intrinsics.areEqual(this.type, asset.type) && Intrinsics.areEqual(this.value, asset.value) && this.tested == asset.tested;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.type.hashCode()) * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.tested);
    }

    public String toString() {
        return "Asset(id=" + this.id + ", taskId=" + this.taskId + ", type=" + this.type + ", value=" + this.value + ", tested=" + this.tested + ")";
    }

    public Asset(long id, long taskId, String type, String value, boolean tested) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.id = id;
        this.taskId = taskId;
        this.type = type;
        this.value = value;
        this.tested = tested;
    }

    public final long getId() {
        return this.id;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final boolean getTested() {
        return this.tested;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }
}
