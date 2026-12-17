package com.honer.artexmobile;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

public final /* data */ class Finding {
    private final long created;
    private final long evidenceId;
    private final long id;
    private final String note;
    private final String poe;
    private final String severity;
    private final String status;
    private final long taskId;
    private final String title;

    public final Finding copy(long id, long taskId, String title, String severity, String poe, String status, String note, long evidenceId, long created) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(poe, "poe");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(note, "note");
        return new Finding(id, taskId, title, severity, poe, status, note, evidenceId, created);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Finding)) {
            return false;
        }
        Finding finding = (Finding) other;
        return this.id == finding.id && this.taskId == finding.taskId && Intrinsics.areEqual(this.title, finding.title) && Intrinsics.areEqual(this.severity, finding.severity) && Intrinsics.areEqual(this.poe, finding.poe) && Intrinsics.areEqual(this.status, finding.status) && Intrinsics.areEqual(this.note, finding.note) && this.evidenceId == finding.evidenceId && this.created == finding.created;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.taskId)) * 31) + this.title.hashCode()) * 31) + this.severity.hashCode()) * 31) + this.poe.hashCode()) * 31) + this.status.hashCode()) * 31) + this.note.hashCode()) * 31) + Long.hashCode(this.evidenceId)) * 31) + Long.hashCode(this.created);
    }

    public String toString() {
        return "Finding(id=" + this.id + ", taskId=" + this.taskId + ", title=" + this.title + ", severity=" + this.severity + ", poe=" + this.poe + ", status=" + this.status + ", note=" + this.note + ", evidenceId=" + this.evidenceId + ", created=" + this.created + ")";
    }

    public Finding(long id, long taskId, String title, String severity, String poe, String status, String note, long evidenceId, long created) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(poe, "poe");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.taskId = taskId;
        this.title = title;
        this.severity = severity;
        this.poe = poe;
        this.status = status;
        this.note = note;
        this.evidenceId = evidenceId;
        this.created = created;
    }

    public final long getCreated() {
        return this.created;
    }

    public final long getEvidenceId() {
        return this.evidenceId;
    }

    public final long getId() {
        return this.id;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPoe() {
        return this.poe;
    }

    public final String getSeverity() {
        return this.severity;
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
}
