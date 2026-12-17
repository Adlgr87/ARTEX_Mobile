package com.honer.artexmobile;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Intent {
    private final String args;
    private final long created;
    private final long id;
    private final String result;
    private final String status;
    private final long taskId;
    private final String title;
    private final String tool;

    public final Intent copy(long id, long taskId, String title, String tool, String args, String status, String result, long created) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new Intent(id, taskId, title, tool, args, status, result, created);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Intent)) {
            return false;
        }
        Intent intent = (Intent) other;
        return this.id == intent.id && this.taskId == intent.taskId && Intrinsics.areEqual(this.title, intent.title) && Intrinsics.areEqual(this.tool, intent.tool) && Intrinsics.areEqual(this.args, intent.args) && Intrinsics.areEqual(this.status, intent.status) && Intrinsics.areEqual(this.result, intent.result) && this.created == intent.created;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.title.hashCode()) * 31) + this.tool.hashCode()) * 31) + this.args.hashCode()) * 31) + this.status.hashCode()) * 31) + this.result.hashCode()) * 31) + Long.hashCode(this.created);
    }

    public String toString() {
        return "Intent(id=" + this.id + ", taskId=" + this.taskId + ", title=" + this.title + ", tool=" + this.tool + ", args=" + this.args + ", status=" + this.status + ", result=" + this.result + ", created=" + this.created + ")";
    }

    public Intent(long id, long taskId, String title, String tool, String args, String status, String result, long created) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.id = id;
        this.taskId = taskId;
        this.title = title;
        this.tool = tool;
        this.args = args;
        this.status = status;
        this.result = result;
        this.created = created;
    }

    public final String getArgs() {
        return this.args;
    }

    public final long getCreated() {
        return this.created;
    }

    public final long getId() {
        return this.id;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTool() {
        return this.tool;
    }
}
