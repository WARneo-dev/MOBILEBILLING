package com.ss.mobile.billing.security;

import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class CryptoUtil {
    private static final String SECRET_KEY = "MY_SECRET_KEY_16";
    private static final String KEY = "1234567890123456";
    private static final String IV = "6543210987654321";

    public static String decrypt(String encryptedData) throws Exception {
        try {
            IvParameterSpec iv = new IvParameterSpec("6543210987654321".getBytes("UTF-8"));
            SecretKeySpec keySpec = new SecretKeySpec("1234567890123456".getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, keySpec, iv);
            byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
            byte[] original = cipher.doFinal(decodedBytes);
            return new String(original);
        } catch (Exception e) {
            throw new RuntimeException("AES decryption failed", e);
        }
    }

    public static String encrypt(String plainText) throws Exception {
        SecretKeySpec key = new SecretKeySpec("MY_SECRET_KEY_16".getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, key);
        return Base64.getEncoder().encodeToString(cipher.doFinal(plainText.getBytes()));
    }
}
