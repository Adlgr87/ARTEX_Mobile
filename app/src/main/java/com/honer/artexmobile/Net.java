package com.honer.artexmobile;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class Net {
    public static final Net INSTANCE = new Net();

    /* compiled from: Net.kt */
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
        if (StringsKt.startsWith(u, "http://", false) || StringsKt.startsWith(u, "https://", false)) {
            return u;
        }
        // F1: no se asume http:// para hosts públicos (evita credenciales en claro).
        return (isPrivateHost(hostOf(u)) ? "http://" : "https://") + u;
    }

    public static String hostOf(String url) {
        String s = StringsKt.trim((CharSequence) url).toString();
        s = StringsKt.substringAfter(s, "://", s);
        s = StringsKt.substringBefore(s, "/", s);
        s = StringsKt.substringBefore(s, "?", s);
        s = StringsKt.substringBefore(s, "#", s);
        if (StringsKt.contains((CharSequence) s, (CharSequence) "@", false)) {
            s = StringsKt.substringAfterLast(s, "@", s);
        }
        if (StringsKt.startsWith(s, "[", false)) {
            int end = StringsKt.indexOf(s, ']', 0, false);
            return end > 0 ? s.substring(0, end + 1) : s;
        }
        // IPv6 literal sin corchetes (::1, fd00::1). No confundir con host:puerto.
        int firstColon = s.indexOf(':');
        if (firstColon >= 0 && s.indexOf(':', firstColon + 1) >= 0) {
            return s.toLowerCase(java.util.Locale.ROOT);
        }
        return StringsKt.substringBefore(s, ":", s).toLowerCase(java.util.Locale.ROOT);
    }

    public static boolean isPrivateHost(String host) {
        String h = StringsKt.trim((CharSequence) host).toString().toLowerCase(java.util.Locale.ROOT);
        if (h.startsWith("[") && h.endsWith("]")) {
            h = h.substring(1, h.length() - 1);
        }
        if (h.length() == 0) {
            return false;
        }
        if (h.equals("localhost") || h.equals("::1") || h.equals("0.0.0.0")) {
            return true;
        }
        if (h.endsWith(".local") || h.endsWith(".lan") || h.endsWith(".internal") || h.endsWith(".home")) {
            return true;
        }
        String[] p = h.split("\\.");
        if (p.length == 4) {
            try {
                int a = Integer.parseInt(p[0]);
                int b = Integer.parseInt(p[1]);
                int c = Integer.parseInt(p[2]);
                int d = Integer.parseInt(p[3]);
                if (a > 255 || b > 255 || c > 255 || d > 255) {
                    return false;
                }
                if (a == 127 || a == 10) {
                    return true;
                }
                if (a == 192 && b == 168) {
                    return true;
                }
                if (a == 172 && b >= 16 && b <= 31) {
                    return true;
                }
                return a == 169 && b == 254;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        // Solo literales IPv6: ULA fc00::/7 y link-local fe80::/10.
        if (h.indexOf(':') < 0 || !h.matches("[0-9a-f:]+")) {
            return false;
        }
        String first = h.split(":", 2)[0];
        if (first.length() < 1 || first.length() > 4) {
            return false;
        }
        try {
            int v = Integer.parseInt(first, 16) << (4 * (4 - first.length()));
            return (v & 0xfe00) == 0xfc00 || (v & 0xffc0) == 0xfe80;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static /* synthetic */ Probe probe$default(Net net, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 10000;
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
