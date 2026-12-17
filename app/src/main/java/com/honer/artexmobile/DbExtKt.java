package com.honer.artexmobile;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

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
