package com.honer.artexmobile;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Net.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/honer/artexmobile/Net;", "", "<init>", "()V", "normalize", "", "url", "probe", "Lcom/honer/artexmobile/Net$Probe;", "urlStr", "timeoutMs", "", "Probe", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Net {
    public static final Net INSTANCE = new Net();

    /* compiled from: Net.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/honer/artexmobile/Net$Probe;", "", "ok", "", "code", "", "detail", "", "<init>", "(ZILjava/lang/String;)V", "getOk", "()Z", "getCode", "()I", "getDetail", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Probe {
        private final int code;
        private final String detail;
        private final boolean ok;

        public static /* synthetic */ Probe copy$default(Probe probe, boolean z, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = probe.ok;
            }
            if ((i2 & 2) != 0) {
                i = probe.code;
            }
            if ((i2 & 4) != 0) {
                str = probe.detail;
            }
            return probe.copy(z, i, str);
        }

        public final Probe copy(boolean ok, int code, String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Probe(ok, code, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Probe)) {
                return false;
            }
            Probe probe = (Probe) other;
            return this.ok == probe.ok && this.code == probe.code && Intrinsics.areEqual(this.detail, probe.detail);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.ok) * 31) + Integer.hashCode(this.code)) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Probe(ok=" + this.ok + ", code=" + this.code + ", detail=" + this.detail + ")";
        }

        public Probe(boolean ok, int code, String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.ok = ok;
            this.code = code;
            this.detail = detail;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    private Net() {
    }

    public final String normalize(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String u = StringsKt.trim((CharSequence) url).toString();
        if (u.length() == 0) {
            return "";
        }
        if (!StringsKt.startsWith(u, "http://", false) && !StringsKt.startsWith(u, "https://", false)) {
            return "http://" + u;
        }
        return u;
    }

    public static /* synthetic */ Probe probe$default(Net net, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = PathInterpolatorCompat.MAX_NUM_POINTS;
        }
        return net.probe(str, i);
    }

    public final Probe probe(String urlStr, int timeoutMs) {
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        if (StringsKt.isBlank(urlStr)) {
            return new Probe(false, -1, "URL vacía");
        }
        try {
            URL u = new URL(urlStr);
            URLConnection openConnection = u.openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection c = (HttpURLConnection) openConnection;
            c.setConnectTimeout(timeoutMs);
            c.setReadTimeout(timeoutMs);
            c.setInstanceFollowRedirects(true);
            c.setRequestMethod("GET");
            c.setRequestProperty("User-Agent", "ARTEX-Mobile/1.1");
            long t0 = System.currentTimeMillis();
            int code = c.getResponseCode();
            long ms = System.currentTimeMillis() - t0;
            try {
                InputStream inputStream = c.getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
            }
            c.disconnect();
            return new Probe(true, code, "HTTP " + code + " · " + ms + " ms");
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            Intrinsics.checkNotNull(message);
            return new Probe(false, -1, StringsKt.take(message, 140));
        }
    }
}
