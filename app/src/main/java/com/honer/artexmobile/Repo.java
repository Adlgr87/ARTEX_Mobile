package com.honer.artexmobile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Repo.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/honer/artexmobile/Repo;", "", "<init>", "()V", "stats", "Lcom/honer/artexmobile/Stats;", "activityAll", "", "Lcom/honer/artexmobile/Act;", "limit", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Repo {
    public static final Repo INSTANCE = new Repo();

    private Repo() {
    }

    public final Stats stats() {
        List<Task> ts = Db.INSTANCE.tasks();
        int running = 0;
        int waiting = 0;
        int done = 0;
        int intents = 0;
        int intentsDone = 0;
        int assets = 0;
        int tested = 0;
        int fOpen = 0;
        int tokens = 0;
        for (Task t : ts) {
            if ("running".equals(t.getStatus())) {
                running++;
            }
            if ("waiting_approval".equals(t.getStatus())) {
                waiting++;
            }
            if ("done".equals(t.getStatus())) {
                done++;
            }
            List<Intent> ins = Db.INSTANCE.intents(t.getId());
            intents += ins.size();
            for (Intent it : ins) {
                if ("done".equals(it.getStatus())) {
                    intentsDone++;
                }
            }
            List<Asset> a = Db.INSTANCE.assets(t.getId());
            assets += a.size();
            for (Asset asset : a) {
                if (asset.getTested()) {
                    tested++;
                }
            }
            for (Finding f : Db.INSTANCE.findings(t.getId())) {
                if ("open".equals(f.getStatus()) || "retest".equals(f.getStatus())) {
                    fOpen++;
                }
            }
            tokens += t.getUsedTokens();
        }
        int findingsTotal = Db.INSTANCE.allFindings().size();
        return new Stats(ts.size(), running, waiting, done, intents, intentsDone, fOpen, findingsTotal, assets, tested, tokens);
    }

    public static /* synthetic */ List activityAll$default(Repo repo, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 12;
        }
        return repo.activityAll(i);
    }

    public final List<Act> activityAll(int limit) {
        ArrayList all = new ArrayList();
        for (Task t : CollectionsKt.take(Db.INSTANCE.tasks(), 20)) {
            all.addAll(Db.INSTANCE.activity(t.getId(), limit));
        }
        ArrayList $this$sortedBy$iv = all;
        return CollectionsKt.takeLast(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator<Act>() {
            @Override // java.util.Comparator
            public final int compare(Act it, Act it2) {
                return ComparisonsKt.compareValues(Long.valueOf(it.getTs()), Long.valueOf(it2.getTs()));
            }
        }), limit);
    }
}
