package com.honer.artexmobile;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;
import java.security.KeyStore;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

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
            kg.init(new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT).setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build());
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
