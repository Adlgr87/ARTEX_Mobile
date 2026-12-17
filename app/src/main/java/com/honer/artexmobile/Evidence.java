package com.honer.artexmobile;

import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Evidence {
    private final long id;
    private final String kind;
    private final String ref;
    private final String request;
    private final String response;
    private final long taskId;
    private final long ts;

    public final Evidence copy(long id, long taskId, String kind, String ref, String request, String response, long ts) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        return new Evidence(id, taskId, kind, ref, request, response, ts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Evidence)) {
            return false;
        }
        Evidence evidence = (Evidence) other;
        return this.id == evidence.id && this.taskId == evidence.taskId && Intrinsics.areEqual(this.kind, evidence.kind) && Intrinsics.areEqual(this.ref, evidence.ref) && Intrinsics.areEqual(this.request, evidence.request) && Intrinsics.areEqual(this.response, evidence.response) && this.ts == evidence.ts;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.kind.hashCode()) * 31) + this.ref.hashCode()) * 31) + this.request.hashCode()) * 31) + this.response.hashCode()) * 31) + Long.hashCode(this.ts);
    }

    public String toString() {
        return "Evidence(id=" + this.id + ", taskId=" + this.taskId + ", kind=" + this.kind + ", ref=" + this.ref + ", request=" + this.request + ", response=" + this.response + ", ts=" + this.ts + ")";
    }

    public Evidence(long id, long taskId, String kind, String ref, String request, String response, long ts) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.id = id;
        this.taskId = taskId;
        this.kind = kind;
        this.ref = ref;
        this.request = request;
        this.response = response;
        this.ts = ts;
    }

    public final long getId() {
        return this.id;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getRequest() {
        return this.request;
    }

    public final String getResponse() {
        return this.response;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final long getTs() {
        return this.ts;
    }
}
