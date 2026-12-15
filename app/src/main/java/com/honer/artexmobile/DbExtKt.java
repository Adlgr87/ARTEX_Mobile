package com.honer.artexmobile;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DbExt.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"stats", "Lcom/honer/artexmobile/Stats;", "Lcom/honer/artexmobile/Db;", "activityAll", "", "Lcom/honer/artexmobile/Act;", "limit", "", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DbExtKt {
    public static final Stats stats(Db $this$stats) {
        Intrinsics.checkNotNullParameter($this$stats, "<this>");
        return Repo.INSTANCE.stats();
    }

    public static final List<Act> activityAll(Db $this$activityAll, int limit) {
        Intrinsics.checkNotNullParameter($this$activityAll, "<this>");
        return Repo.INSTANCE.activityAll(limit);
    }
}
