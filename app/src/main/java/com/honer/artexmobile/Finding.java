package com.honer.artexmobile;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Db.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/honer/artexmobile/Finding;", "", "id", "", "taskId", "title", "", "severity", "poe", NotificationCompat.CATEGORY_STATUS, "note", "evidenceId", "created", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()J", "getTaskId", "getTitle", "()Ljava/lang/String;", "getSeverity", "getPoe", "getStatus", "getNote", "getEvidenceId", "getCreated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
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
