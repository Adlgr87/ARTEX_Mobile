package com.honer.artexmobile;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.fail;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class BackupCryptoTest {

    @Test
    public void encryptedPayloadRoundTrips() throws Exception {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        SecretKey key = derive("correct horse battery staple", salt, 120000);
        byte[] plain = "ARTEX Mobile backup v2".getBytes(StandardCharsets.UTF_8);

        String packed = encrypt(key, plain);

        assertArrayEquals(plain, decrypt(key, packed));
    }

    @Test
    public void wrongPasswordIsRejectedByGcm() throws Exception {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        SecretKey right = derive("right-password", salt, 120000);
        SecretKey wrong = derive("wrong-password", salt, 120000);
        String packed = encrypt(right, "secret".getBytes(StandardCharsets.UTF_8));

        try {
            decrypt(wrong, packed);
            fail("Una contraseña errónea no debe descifrar la copia");
        } catch (InvocationTargetException expected) {
            // GCM debe rechazar el cifrado antes de devolver datos.
        }
    }

    @Test
    public void tamperedCiphertextIsRejected() throws Exception {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        SecretKey key = derive("password", salt, 120000);
        String packed = encrypt(key, "secret".getBytes(StandardCharsets.UTF_8));
        String[] parts = packed.split(":");
        byte[] ciphertext = android.util.Base64.decode(parts[1], android.util.Base64.NO_WRAP);
        ciphertext[ciphertext.length - 1] ^= 0x01;
        String tampered = parts[0] + ":"
            + android.util.Base64.encodeToString(ciphertext, android.util.Base64.NO_WRAP);

        try {
            decrypt(key, tampered);
            fail("Una copia modificada no debe descifrarse");
        } catch (InvocationTargetException expected) {
            // El tag GCM detecta cualquier modificación.
        }
    }

    private static SecretKey derive(String password, byte[] salt, int iterations) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, 256);
        try {
            return new SecretKeySpec(
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).getEncoded(),
                "AES"
            );
        } finally {
            spec.clearPassword();
        }
    }

    private static String encrypt(SecretKey key, byte[] plain) throws Exception {
        Method method = Backup.class.getDeclaredMethod("encrypt", SecretKey.class, byte[].class);
        method.setAccessible(true);
        return (String) method.invoke(null, key, plain);
    }

    private static byte[] decrypt(SecretKey key, String packed) throws Exception {
        Method method = Backup.class.getDeclaredMethod("decrypt", SecretKey.class, String.class);
        method.setAccessible(true);
        return (byte[]) method.invoke(null, key, packed);
    }
}
