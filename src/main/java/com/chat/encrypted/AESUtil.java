package com.chat.encrypted;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESUtil {

    private static final String ALGO = "AES";
    private static final SecretKey secretKey = generateKey();

    private static SecretKey generateKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(ALGO);
            keyGen.init(128); // 128-bit AES
            return keyGen.generateKey();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String encrypt(String data) {
        try {
            Cipher cipher = Cipher.getInstance(ALGO);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String decrypt(String encryptedData) {
        try {
            Cipher cipher = Cipher.getInstance(ALGO);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decoded = Base64.getDecoder().decode(encryptedData);
            byte[] decrypted = cipher.doFinal(decoded);
            return new String(decrypted);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Anahtar bilgisini paylaşmak istersen buradan Base64 ile alabilirsin
    public static String getSecretKeyBase64() {
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }

    // Harici anahtar set etmek istersen (başka client/server ile paylaşmak için)
    public static void setSecretKeyFromBase64(String keyBase64) {
        byte[] decodedKey = Base64.getDecoder().decode(keyBase64);
        SecretKeySpec keySpec = new SecretKeySpec(decodedKey, ALGO);
        try {
            java.lang.reflect.Field keyField = AESUtil.class.getDeclaredField("secretKey");
            keyField.setAccessible(true);
            keyField.set(null, keySpec);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
