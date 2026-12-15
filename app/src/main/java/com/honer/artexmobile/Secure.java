package com.honer.artexmobile;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.security.KeyStore;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: Secure.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\b\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/honer/artexmobile/Secure;", "", "<init>", "()V", "ALIAS", "", "PREFIX", "encrypt", "plain", "decrypt", "v", "key", "Ljavax/crypto/SecretKey;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Secure {
    private static final String ALIAS = "artex_llm_key_v1";
    public static final Secure INSTANCE = new Secure();
    private static final String PREFIX = "enc:v1:";

    private Secure() {
    }

    public final String encrypt(String plain) {
        Intrinsics.checkNotNullParameter(plain, "plain");
        if ((plain.length() == 0) || StringsKt.startsWith(plain, PREFIX, false)) {
            return plain;
        }
        try {
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(1, key());
            byte[] bytes = plain.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] ct = c.doFinal(bytes);
            return PREFIX + Base64.encodeToString(c.getIV(), 2) + ":" + Base64.encodeToString(ct, 2);
        } catch (Exception e) {
            return plain;
        }
    }

    public final String decrypt(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!StringsKt.startsWith(v, PREFIX, false)) {
            return v;
        }
        try {
            String substring = v.substring(7);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            List p = StringsKt.split((CharSequence) substring, new String[]{":"}, false, 0);
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(2, key(), new GCMParameterSpec(128, Base64.decode((String) p.get(0), 2)));
            byte[] doFinal = c.doFinal(Base64.decode((String) p.get(1), 2));
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return new String(doFinal, Charsets.UTF_8);
        } catch (Exception e) {
            return "";
        }
    }

    private final SecretKey key() throws Exception {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        KeyStore.Entry entry = ks.getEntry(ALIAS, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry == null) {
            KeyGenerator kg = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            kg.init(new KeyGenParameterSpec.Builder(ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            SecretKey generateKey = kg.generateKey();
            Intrinsics.checkNotNullExpressionValue(generateKey, "generateKey(...)");
            return generateKey;
        }
        KeyStore.SecretKeyEntry it = secretKeyEntry;
        SecretKey secretKey = it.getSecretKey();
        Intrinsics.checkNotNullExpressionValue(secretKey, "getSecretKey(...)");
        return secretKey;
    }
}
