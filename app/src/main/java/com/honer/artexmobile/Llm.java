package com.honer.artexmobile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Llm.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eJ8\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\t¨\u0006\u0014"}, d2 = {"Lcom/honer/artexmobile/Llm;", "", "<init>", "()V", "chat", "Lcom/honer/artexmobile/Llm$R;", "profile", "Lcom/honer/artexmobile/LlmProfile;", "system", "", "user", "maxTokens", "", "temp", "", "once", "tokenField", "extractJson", "s", "R", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Llm {
    public static final Llm INSTANCE = new Llm();

    /* compiled from: Llm.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/honer/artexmobile/Llm$R;", "", "ok", "", "content", "", "tokens", "", "error", "<init>", "(ZLjava/lang/String;ILjava/lang/String;)V", "getOk", "()Z", "getContent", "()Ljava/lang/String;", "getTokens", "()I", "getError", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class R {
        private final String content;
        private final String error;
        private final boolean ok;
        private final int tokens;

        public R(boolean ok, String content, int tokens, String error) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(error, "error");
            this.ok = ok;
            this.content = content;
            this.tokens = tokens;
            this.error = error;
        }

        public /* synthetic */ R(boolean z, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, str, i, (i2 & 8) != 0 ? "" : str2);
        }

        public final String getContent() {
            return this.content;
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final int getTokens() {
            return this.tokens;
        }
    }

    private Llm() {
    }

    public static /* synthetic */ R chat$default(Llm llm, LlmProfile llmProfile, String str, String str2, int i, double d, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 1400;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            d = 0.2d;
        }
        return llm.chat(llmProfile, str, str2, i3, d);
    }

    public final R chat(LlmProfile profile, String system, String user, int maxTokens, double temp) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(user, "user");
        R r = once(profile, system, user, maxTokens, temp, "max_tokens");
        if (r.getOk()) {
            return r;
        }
        if (StringsKt.startsWith(r.getError(), "HTTP 400", false) && StringsKt.contains((CharSequence) r.getError(), (CharSequence) "max_tokens", true)) {
            R r2 = once(profile, system, user, maxTokens, temp, "max_completion_tokens");
            if (r2.getOk()) {
                return r2;
            }
        }
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0152, code lost:
    
        if (r22 == null) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final R once(LlmProfile profile, String system, String user, int maxTokens, double temp, String tokenField) {
        try {
            String base = StringsKt.trimEnd(StringsKt.trim((CharSequence) profile.getBaseUrl()).toString(), '/');
            URL url = new URL(base + "/chat/completions");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(120000);
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            if (!StringsKt.isBlank(profile.getApiKey())) {
                conn.setRequestProperty("Authorization", "Bearer " + profile.getApiKey());
            }
            JSONArray msgs = new JSONArray();
            msgs.put(new JSONObject().put("role", "system").put("content", system));
            msgs.put(new JSONObject().put("role", "user").put("content", user));
            JSONObject body = new JSONObject();
            body.put("model", profile.getModel());
            body.put(tokenField, maxTokens);
            body.put("temperature", temp);
            body.put("messages", msgs);

            byte[] bytes = body.toString().getBytes(Charsets.UTF_8);
            OutputStream out = conn.getOutputStream();
            try {
                out.write(bytes);
            } finally {
                out.close();
            }

            int code = conn.getResponseCode();
            InputStream stream = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
            String text = "";
            if (stream != null) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(stream, Charsets.UTF_8), 8192);
                try {
                    text = TextStreamsKt.readText(reader);
                } finally {
                    reader.close();
                }
            }
            if (code < 200 || code >= 300) {
                return new R(false, "", 0, "HTTP " + code + ": " + StringsKt.take(text, 300));
            }
            JSONObject json = new JSONObject(text);
            JSONArray choices = json.optJSONArray("choices");
            if (choices == null || choices.length() == 0) {
                return new R(false, "", 0, "Respuesta sin choices");
            }
            JSONObject msg = choices.getJSONObject(0).optJSONObject("message");
            String content = msg != null ? msg.optString("content", "") : "";
            if (StringsKt.isBlank(content)) {
                return new R(false, "", 0, "Contenido vacío");
            }
            JSONObject usage = json.optJSONObject("usage");
            int tokens = usage != null ? usage.optInt("total_tokens", 0) : 0;
            return new R(true, content, tokens, null);
        } catch (Exception e) {
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new R(false, "", 0, simpleName + ": " + message);
        }
    }

    public final String extractJson(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int a = StringsKt.indexOf((CharSequence) s, '{', 0, false);
        int b = StringsKt.lastIndexOf((CharSequence) s, '}', 0, false);
        if (a < 0 || b <= a) {
            return null;
        }
        String substring = s.substring(a, b + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
}
