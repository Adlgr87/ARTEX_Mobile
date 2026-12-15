package com.honer.artexmobile;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Db.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/honer/artexmobile/LlmProfile;", "", "id", "", "name", "", "baseUrl", "apiKey", "model", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getBaseUrl", "getApiKey", "getModel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LlmProfile {
    private final String apiKey;
    private final String baseUrl;
    private final long id;
    private final String model;
    private final String name;

    public static /* synthetic */ LlmProfile copy$default(LlmProfile llmProfile, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = llmProfile.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = llmProfile.name;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = llmProfile.baseUrl;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = llmProfile.apiKey;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = llmProfile.model;
        }
        return llmProfile.copy(j2, str5, str6, str7, str4);
    }

    public final LlmProfile copy(long id, String name, String baseUrl, String apiKey, String model) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        return new LlmProfile(id, name, baseUrl, apiKey, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LlmProfile)) {
            return false;
        }
        LlmProfile llmProfile = (LlmProfile) other;
        return this.id == llmProfile.id && Intrinsics.areEqual(this.name, llmProfile.name) && Intrinsics.areEqual(this.baseUrl, llmProfile.baseUrl) && Intrinsics.areEqual(this.apiKey, llmProfile.apiKey) && Intrinsics.areEqual(this.model, llmProfile.model);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.apiKey.hashCode()) * 31) + this.model.hashCode();
    }

    public String toString() {
        return "LlmProfile(id=" + this.id + ", name=" + this.name + ", baseUrl=" + this.baseUrl + ", apiKey=" + this.apiKey + ", model=" + this.model + ")";
    }

    public LlmProfile(long id, String name, String baseUrl, String apiKey, String model) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        this.id = id;
        this.name = name;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.model = model;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }
}
