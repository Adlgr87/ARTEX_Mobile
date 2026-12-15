package com.honer.artexmobile;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.honer.artexmobile.Priv;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: Tools.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0002J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010&\u001a\u00020\u000bJ\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u000bH\u0002J \u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010*\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010,\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/honer/artexmobile/Tools;", "", "<init>", "()V", "URL_RE", "Lkotlin/text/Regex;", "IP_RE", "DOMAIN_RE", "SAFE_ARG", "FILE_TLDS", "", "", "FATAL", "", "execute", "Lcom/honer/artexmobile/Tools$ExecResult;", "ctx", "Landroid/content/Context;", "task", "Lcom/honer/artexmobile/Task;", "intent", "Lcom/honer/artexmobile/Intent;", "normalizeHost", "raw", "hostFromUrl", "u", "ipToLong", "", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "ipInCidr", "", "host", "cidr", "inScope", "scope", "hostRaw", "hostsIn", "cmd", "runHttp", "runBash", "runTool", "runDns", "runTcp", "runRetest", "ExecResult", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Tools {
    public static final Tools INSTANCE = new Tools();
    private static final Regex URL_RE = new Regex("https?://[^\\s'\"<>]+");
    private static final Regex IP_RE = new Regex("\\b\\d{1,3}(?:\\.\\d{1,3}){3}\\b");
    private static final Regex DOMAIN_RE = new Regex("\\b(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,62}[a-zA-Z0-9])?\\.)+[a-zA-Z]{2,24}\\b");
    private static final Regex SAFE_ARG = new Regex("^[A-Za-z0-9 _.:/?=&%#@+,~\\-]*$");
    private static final Set<String> FILE_TLDS = new java.util.HashSet<>(java.util.Arrays.asList(new String[]{"php", "html", "htm", "asp", "aspx", "jsp", "js", "css", "png", "jpg", "jpeg", "gif", "svg", "pdf", "txt", "json", "xml", "zip", "tar", "gz", "bak", "conf", "log", "db", "sql", "sh", "py", "rb", "pl", "yaml", "yml", "ini", "env", "md"}));
    private static final List<Regex> FATAL = java.util.Arrays.asList(new Regex[]{new Regex("(?i)(^|[;&|]\\s*)rm\\s+-[a-z]*[rf][a-z]*\\s+(/|/\\*|/system|/data|/sdcard|/storage)(\\s|$|/)"), new Regex("(?i)\\b(mkfs(\\.[a-z0-9]+)?\\s|dd\\s+if=\\S*\\s+of=/dev/)"), new Regex("(?i)(^|[;&|]\\s*)(reboot|shutdown|poweroff)(\\s|$)")});

    /* compiled from: Tools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/honer/artexmobile/Tools$ExecResult;", "", "output", "", "evidenceId", "", "ok", "", "<init>", "(Ljava/lang/String;JZ)V", "getOutput", "()Ljava/lang/String;", "getEvidenceId", "()J", "getOk", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ExecResult {
        private final long evidenceId;
        private final boolean ok;
        private final String output;

        public static /* synthetic */ ExecResult copy$default(ExecResult execResult, String str, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = execResult.output;
            }
            if ((i & 2) != 0) {
                j = execResult.evidenceId;
            }
            if ((i & 4) != 0) {
                z = execResult.ok;
            }
            return execResult.copy(str, j, z);
        }

        public final ExecResult copy(String output, long evidenceId, boolean ok) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new ExecResult(output, evidenceId, ok);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecResult)) {
                return false;
            }
            ExecResult execResult = (ExecResult) other;
            return Intrinsics.areEqual(this.output, execResult.output) && this.evidenceId == execResult.evidenceId && this.ok == execResult.ok;
        }

        public int hashCode() {
            return (((this.output.hashCode() * 31) + Long.hashCode(this.evidenceId)) * 31) + Boolean.hashCode(this.ok);
        }

        public String toString() {
            return "ExecResult(output=" + this.output + ", evidenceId=" + this.evidenceId + ", ok=" + this.ok + ")";
        }

        public ExecResult(String output, long evidenceId, boolean ok) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
            this.evidenceId = evidenceId;
            this.ok = ok;
        }

        public final long getEvidenceId() {
            return this.evidenceId;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getOutput() {
            return this.output;
        }
    }

    private Tools() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final ExecResult execute(Context ctx, Task task, Intent intent) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String tool = intent.getTool();
        switch (tool.hashCode()) {
            case -934411963:
                if (tool.equals("retest")) {
                    return runRetest(ctx, task, intent);
                }
                break;
            case 99625:
                if (tool.equals("dns")) {
                    return runDns(task, intent);
                }
                break;
            case 114657:
                if (tool.equals("tcp")) {
                    return runTcp(task, intent);
                }
                break;
            case 3016404:
                if (tool.equals("bash")) {
                    return runBash(ctx, task, intent.getArgs());
                }
                break;
            case 3213448:
                if (tool.equals("http")) {
                    return runHttp(task, intent);
                }
                break;
            case 3565976:
                if (tool.equals("tool")) {
                    return runTool(ctx, task, intent);
                }
                break;
        }
        return new ExecResult("Herramienta desconocida: " + intent.getTool(), -1L, false);
    }

    private final String normalizeHost(String raw) {
        String h = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        if (StringsKt.startsWith(h, "http://", false) || StringsKt.startsWith(h, "https://", false)) {
            h = hostFromUrl(h);
        }
        if (StringsKt.startsWith(h, "[", false)) {
            h = StringsKt.replace(StringsKt.substringBefore(h, "]", h), "[", "", false);
        } else {
            CharSequence $this$count$iv = h;
            int count$iv = 0;
            for (int i = 0; i < $this$count$iv.length(); i++) {
                char element$iv = $this$count$iv.charAt(i);
                if (element$iv == ':') {
                    count$iv++;
                }
            }
            if (count$iv == 1) {
                h = StringsKt.substringBefore(h, ':', h);
            }
        }
        return StringsKt.trimEnd(h, '.');
    }

    private final String hostFromUrl(String u) {
        try {
            String host = new URL(u).getHost();
            if (host == null) {
                host = "";
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception e) {
            String s0 = StringsKt.replace(StringsKt.replace(u, "https://", "", false), "http://", "", false);
            String s1 = StringsKt.substringBefore(s0, '/', s0);
            String s2 = StringsKt.substringBefore(s1, '?', s1);
            String s = StringsKt.substringBefore(s2, '#', s2);
            String lowerCase2 = (StringsKt.startsWith(s, "[", false) ? StringsKt.replace(StringsKt.substringBefore(s, "]", s), "[", "", false) : StringsKt.substringBefore(s, ':', s)).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return lowerCase2;
        }
    }

    private final Long ipToLong(String s) {
        int v;
        List<String> p = StringsKt.split((CharSequence) s, new String[]{"."}, false, 0);
        if (p.size() != 4) {
            return null;
        }
        long r = 0;
        for (String x : p) {
            Integer intOrNull = StringsKt.toIntOrNull(x);
            if (intOrNull == null || (v = intOrNull.intValue()) < 0 || v > 255) {
                return null;
            }
            r = (256 * r) + v;
        }
        return Long.valueOf(r);
    }

    private final boolean ipInCidr(String host, String cidr) {
        Long ipToLong;
        List parts = StringsKt.split((CharSequence) cidr, new String[]{"/"}, false, 0);
        if (parts.size() != 2 || (ipToLong = ipToLong((String) parts.get(0))) == null) {
            return false;
        }
        long base = ipToLong.longValue();
        Integer intOrNull = StringsKt.toIntOrNull((String) parts.get(1));
        if (intOrNull == null) {
            return false;
        }
        int bits = intOrNull.intValue();
        Long ipToLong2 = ipToLong(host);
        if (ipToLong2 == null) {
            return false;
        }
        long hip = ipToLong2.longValue();
        if (bits <= 0) {
            return true;
        }
        if (bits >= 32) {
            return hip == base;
        }
        long mask = 4294967295L & (4294967295L << (32 - bits));
        return (hip & mask) == (base & mask);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r3.equals("::1") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r3.equals("localhost") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (r3.equals("127.0.0.1") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0043, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean inScope(String scope, String hostRaw) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(hostRaw, "hostRaw");
        String host = normalizeHost(hostRaw);
        if (StringsKt.isBlank(host)) {
            return false;
        }
        if ("localhost".equals(host) || "127.0.0.1".equals(host) || "::1".equals(host)) {
            return true;
        }
        List<String> entries = new ArrayList<>();
        for (String raw : new Regex("[,\\s]+").split(scope, 0)) {
            String lower = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            if (lower.length() > 0) {
                entries.add(lower);
            }
        }
        if (entries.isEmpty()) {
            return false;
        }
        for (String raw : entries) {
            String e = raw;
            if (StringsKt.startsWith(e, "http://", false) || StringsKt.startsWith(e, "https://", false)) {
                e = hostFromUrl(e);
            }
            if (StringsKt.startsWith(e, "*.", false)) {
                e = e.substring(2);
            }
            String e2 = StringsKt.trimEnd(e, '.');
            if (StringsKt.isBlank(e2)) {
                continue;
            }
            if (StringsKt.contains((CharSequence) e2, (CharSequence) "/", false)) {
                if (ipInCidr(host, e2) || Intrinsics.areEqual(host, StringsKt.substringBefore(e2, "/", e2))) {
                    return true;
                }
            } else if (Intrinsics.areEqual(host, e2) || StringsKt.endsWith(host, "." + e2, false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    public final List<String> hostsIn(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        LinkedHashSet<String> found = new LinkedHashSet<>();
        List<String> urls = new ArrayList<>();
        for (java.util.Iterator<MatchResult> itm = URL_RE.findAll(cmd, 0).iterator(); itm.hasNext(); ) {
            MatchResult m = itm.next();
            urls.add(m.getValue());
        }
        for (String url : urls) {
            String host = hostFromUrl(url);
            if (!StringsKt.isBlank(host)) {
                found.add(host);
            }
        }
        for (java.util.Iterator<MatchResult> itm2 = IP_RE.findAll(cmd, 0).iterator(); itm2.hasNext(); ) {
            MatchResult m2 = itm2.next();
            found.add(m2.getValue());
        }
        for (java.util.Iterator<MatchResult> itm3 = DOMAIN_RE.findAll(cmd, 0).iterator(); itm3.hasNext(); ) {
            MatchResult m3 = itm3.next();
            String dom = m3.getValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(dom, "toLowerCase(...)");
            boolean covered = false;
            for (String url2 : urls) {
                String lowUrl = url2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowUrl, "toLowerCase(...)");
                if (StringsKt.contains(lowUrl, dom, false)) {
                    covered = true;
                    break;
                }
            }
            if (covered) {
                continue;
            }
            if (FILE_TLDS.contains(StringsKt.substringAfterLast(dom, '.', (String) null))) {
                continue;
            }
            found.add(dom);
        }
        return CollectionsKt.toList(found);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String hostsIn$lambda$3(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d2, code lost:
    
        if (r20 == null) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ExecResult runHttp(Task task, Intent intent) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(intent.getArgs());
        } catch (Exception e) {
            jSONObject = new JSONObject();
        }
        JSONObject a = jSONObject;
        String optString = a.optString("method", "GET");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String upperCase = StringsKt.trim((CharSequence) optString).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str2 = upperCase;
        if (StringsKt.isBlank(str2)) {
            str2 = "GET";
        }
        String method = str2;
        String optString2 = a.optString("url", "");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String urlStr = StringsKt.trim((CharSequence) optString2).toString();
        if (StringsKt.isBlank(urlStr)) {
            return new ExecResult("Falta el campo url", -1L, false);
        }
        try {
            URL url = new URL(urlStr);
            String host = url.getHost();
            if (host == null) {
                host = "";
            }
            String host2 = host;
            if (!inScope(task.getScope(), host2)) {
                return new ExecResult("BLOQUEADO por scope: " + host2 + " no está en '" + task.getScope() + "'", -1L, false);
            }
            int code = -1;
            String respText = "";
            String reqHeaders = "{}";
            String bodyStr = a.optString("body", "");
            HttpURLConnection conn = null;
            try {
                conn = (HttpURLConnection) url.openConnection();
                conn.setConnectTimeout(15000);
                conn.setReadTimeout(30000);
                conn.setInstanceFollowRedirects(a.optBoolean("follow_redirects", true));
                try {
                    conn.setRequestMethod(method);
                } catch (Exception e2) {
                    conn.setRequestMethod("POST");
                }
                conn.setRequestProperty("User-Agent", "ARTEX-Mobile/1.1");
                JSONObject hdr = a.optJSONObject("headers");
                if (hdr != null) {
                    reqHeaders = hdr.toString();
                    Iterator<String> keys = hdr.keys();
                    while (keys.hasNext()) {
                        String k = keys.next();
                        conn.setRequestProperty(k, hdr.optString(k, ""));
                    }
                }
                if (!StringsKt.isBlank(bodyStr) && !"GET".equals(method) && !"HEAD".equals(method)) {
                    conn.setDoOutput(true);
                    byte[] bytes = bodyStr.getBytes(Charsets.UTF_8);
                    OutputStream out = conn.getOutputStream();
                    try {
                        out.write(bytes);
                    } finally {
                        out.close();
                    }
                }
                code = conn.getResponseCode();
                InputStream st = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
                if (st != null) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(st, Charsets.UTF_8), 8192);
                    try {
                        respText = TextStreamsKt.readText(reader);
                    } finally {
                        reader.close();
                    }
                }
            } catch (Exception e3) {
                respText = "Error: " + e3.getMessage();
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
            String reqDump = method + " " + urlStr + "\n" + reqHeaders + "\n\n" + bodyStr;
            String respDump = "HTTP " + code + "\n\n" + StringsKt.take(respText, 50000);
            long eid = Db.INSTANCE.addEvidence(task.getId(), "http", method + " " + urlStr, reqDump, respDump);
            Db.INSTANCE.addAsset(task.getId(), "url", urlStr);
            Db.INSTANCE.markAssetTested(task.getId(), urlStr);
            return new ExecResult("HTTP " + code + "\n\n" + StringsKt.take(respText, 8000), eid, code >= 200 && code < 400);
        } catch (Exception e) {
            return new ExecResult("Error HTTP: " + e.getMessage(), -1L, false);
        }
    }

    private final ExecResult runBash(Context ctx, Task task, String cmd) {
        if (StringsKt.isBlank(cmd)) {
            return new ExecResult("Comando vacío", -1L, false);
        }
        for (Regex re : FATAL) {
            if (re.containsMatchIn(cmd)) {
                return new ExecResult("BLOQUEADO (seguridad del dispositivo): el comando intenta borrar el sistema o apagar/reiniciar el teléfono. Reformula el intent.", -1L, false);
            }
        }
        List<String> hosts = hostsIn(cmd);
        List $this$filter$iv = hosts;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!INSTANCE.inScope(task.getScope(), it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List outScope = (List) destination$iv$iv;
        if (!(!outScope.isEmpty())) {
            Priv.Res r = Priv.INSTANCE.exec(ctx, cmd, Priv.INSTANCE.modeFromSetting(), 120);
            String resp = "exit=" + r.getCode() + " backend=" + r.getBackend() + "\n" + r.getOut();
            long eid = Db.INSTANCE.addEvidence(task.getId(), "bash", cmd, cmd, StringsKt.take(resp, 50000));
            for (String h : hosts) {
                Db.INSTANCE.addAsset(task.getId(), "host", h);
                Db.INSTANCE.markAssetTested(task.getId(), h);
            }
            return new ExecResult("[" + r.getBackend() + " exit " + r.getCode() + "]\n" + StringsKt.take(r.getOut(), 8000), eid, r.getCode() == 0);
        }
        return new ExecResult("BLOQUEADO por scope: " + android.text.TextUtils.join(", ", outScope) + " fuera de '" + task.getScope() + "'", -1L, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final ExecResult runTool(Context ctx, Task task, Intent intent) {
        JSONObject a;
        String cmd;
        try {
            a = new JSONObject(intent.getArgs());
        } catch (Exception e) {
            a = new JSONObject();
        }
        String optString = a.optString("name", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String name = StringsKt.trim((CharSequence) optString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
        String optString2 = a.optString("target", "");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String target = StringsKt.trim((CharSequence) optString2).toString();
        String optString3 = a.optString("extra", "");
        Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        String extra = StringsKt.trim((CharSequence) optString3).toString();
        if (StringsKt.isBlank(name) || StringsKt.isBlank(target)) {
            return new ExecResult("Faltan los campos name y target", -1L, false);
        }
        if (!SAFE_ARG.matches(name) || !SAFE_ARG.matches(target) || !SAFE_ARG.matches(extra)) {
            return new ExecResult("Argumentos con caracteres no permitidos", -1L, false);
        }
        String str = Db.INSTANCE.setting("noise", "balanced");
        int noise = Intrinsics.areEqual(str, "quiet") ? 1 : Intrinsics.areEqual(str, "aggressive") ? 20 : 5;
        String ex = StringsKt.isBlank(extra) ? "" : " " + extra;
        switch (name.hashCode()) {
            case -1034652396:
                if (name.equals("nuclei")) {
                    cmd = "nuclei -u " + target + " -rl " + noise + " -silent -jsonl" + ex;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case -894931762:
                if (name.equals("sqlmap")) {
                    cmd = "sqlmap -u " + target + " --batch --smart --level 1 --risk 1 --threads " + noise + ex;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 99458:
                if (name.equals("dig")) {
                    cmd = "dig +short " + target + ex;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 3065388:
                if (name.equals("curl")) {
                    cmd = "curl -s -i --max-time 20" + ex + " " + target;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 3384878:
                if (name.equals("nmap")) {
                    cmd = "nmap -sT -Pn -T2 --max-rate " + noise + " --max-retries 1" + ex + " " + target;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 104821899:
                if (name.equals("nikto")) {
                    cmd = "nikto -h " + target + " -Tuning 123bde -maxtime 120s" + ex;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 113107304:
                if (name.equals("whois")) {
                    cmd = "whois " + target;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            case 1309342224:
                if (name.equals("whatweb")) {
                    cmd = "whatweb -a 1 --no-errors " + target + ex;
                    break;
                }
                cmd = name + ex + " " + target;
                break;
            default:
                cmd = name + ex + " " + target;
                break;
        }
        return runBash(ctx, task, cmd);
    }

    private final ExecResult runDns(Task task, Intent intent) {
        JSONObject jSONObject;
        String out;
        try {
            jSONObject = new JSONObject(intent.getArgs());
        } catch (Exception e) {
            jSONObject = new JSONObject();
        }
        JSONObject a = jSONObject;
        String optString = a.optString("host", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String host = StringsKt.trim((CharSequence) optString).toString();
        if (StringsKt.isBlank(host)) {
            return new ExecResult("Falta el campo host", -1L, false);
        }
        if (!inScope(task.getScope(), host)) {
            return new ExecResult("BLOQUEADO por scope: " + host, -1L, false);
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(host);
            Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
            out = ArraysKt.joinToString(allByName, "\n", "", "", 0, "...", new Function1() { // from class: com.honer.artexmobile.Tools$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence runDns$lambda$9;
                    runDns$lambda$9 = Tools.runDns$lambda$9((InetAddress) obj);
                    return runDns$lambda$9;
                }
            });
        } catch (Exception e2) {
            out = "Error DNS: " + e2.getMessage();
        }
        long eid = Db.INSTANCE.addEvidence(task.getId(), "dns", host, "resolve " + host, out);
        Db.INSTANCE.addAsset(task.getId(), "host", host);
        Db.INSTANCE.markAssetTested(task.getId(), host);
        return new ExecResult(out, eid, !StringsKt.startsWith(out, "Error", false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence runDns$lambda$9(InetAddress it) {
        return it.getHostName() + " -> " + it.getHostAddress();
    }

    private final ExecResult runTcp(Task task, Intent intent) {
        JSONObject a;
        try {
            a = new JSONObject(intent.getArgs());
        } catch (Exception e) {
            a = new JSONObject();
        }
        String host = StringsKt.trim((CharSequence) a.optString("host", "")).toString();
        int port = a.optInt("port", 0);
        if (StringsKt.isBlank(host) || port <= 0 || port > 65535) {
            return new ExecResult("Faltan host o port válido", -1L, false);
        }
        if (!inScope(task.getScope(), host)) {
            return new ExecResult("BLOQUEADO por scope: " + host, -1L, false);
        }
        String out;
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(host, port), 10000);
            out = "ABIERTO " + host + ":" + port;
        } catch (Exception e2) {
            out = "CERRADO/FILTRADO " + host + ":" + port + " (" + e2.getClass().getSimpleName() + ")";
        } finally {
            try {
                socket.close();
            } catch (Exception ignored) {
            }
        }
        long eid = Db.INSTANCE.addEvidence(task.getId(), "tcp", host + ":" + port, "connect " + host + ":" + port, out);
        Db.INSTANCE.addAsset(task.getId(), "service", host + ":" + port);
        return new ExecResult(out, eid, StringsKt.startsWith(out, "ABIERTO", false));
    }

    private final ExecResult runRetest(Context ctx, Task task, Intent intent) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(intent.getArgs());
        } catch (Exception e) {
            jSONObject = new JSONObject();
        }
        JSONObject a = jSONObject;
        long eid = a.optLong("evidence_id", -1L);
        Evidence ev = Db.INSTANCE.evidence(eid);
        if (ev == null) {
            return new ExecResult("Evidencia #" + eid + " no encontrada", -1L, false);
        }
        String kind = ev.getKind();
        if (Intrinsics.areEqual(kind, "bash")) {
            return runBash(ctx, task, ev.getRef());
        }
        if (!Intrinsics.areEqual(kind, "http")) {
            return new ExecResult("Retest no soportado para " + ev.getKind(), -1L, false);
        }
        List sections = StringsKt.split((CharSequence) ev.getRequest(), new String[]{"\n\n"}, false, 2);
        List lines = StringsKt.lines((CharSequence) sections.get(0));
        String first = (String) CollectionsKt.firstOrNull(lines);
        Object obj = "";
        if (first == null) {
            first = "";
        }
        String hdrs = CollectionsKt.joinToString(CollectionsKt.drop(lines, 1), "", "", "", 0, "...", null);
        String body = sections.size() > 1 ? (String) sections.get(1) : "";
        List p = StringsKt.split((CharSequence) StringsKt.trim((CharSequence) first).toString(), new String[]{" "}, false, 0);
        JSONObject o = new JSONObject();
        try {
            o.put("method", p.size() > 0 ? p.get(0) : "GET");
            if (1 < p.size()) {
                obj = p.get(1);
            }
            o.put("url", obj);
            String str = hdrs;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            o.put("headers", new JSONObject(str));
            o.put("body", body);
        } catch (Exception e2) {
            return new ExecResult("Retest: petición original ilegible", -1L, false);
        }
        long id = intent.getId();
        long taskId = intent.getTaskId();
        String title = intent.getTitle();
        String jSONObject2 = o.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        Intent fake = new Intent(id, taskId, title, "http", jSONObject2, intent.getStatus(), intent.getResult(), intent.getCreated());
        return runHttp(task, fake);
    }
}
