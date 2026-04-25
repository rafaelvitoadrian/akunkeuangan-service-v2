package com.vito.akunkeuangan.config;

import java.security.SecureRandom;
import org.apache.commons.lang3.RandomStringUtils;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Hex;

public class PasswordHelper {
    private static SecureRandom RND = new SecureRandom();

    private PasswordHelper() {
    }

    public static String getRandomString(int length) {
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Length parameter must be an even number!");
        } else {
            byte[] bytes = new byte[length / 2];
            RND.nextBytes(bytes);
            return Hex.toHexString(bytes);
        }
    }

    public static byte[] hashSHA256(String text) {
        try {
            Digest digest = new SHA256Digest();
            byte[] result = new byte[digest.getDigestSize()];
            digest.update(text.getBytes("UTF-8"), 0, text.length());
            digest.doFinal(result, 0);
            return result;
        } catch (Exception var3) {
            throw new IllegalArgumentException(var3);
        }
    }

    public static String hexEncode(byte[] bytes) {
        return Hex.toHexString(bytes);
    }

    public static String getNewPasswordSalt() {
        return getRandomString(48);
    }

    public static String getPasswordHash(String salt, String password) {
        return hexEncode(hashSHA256(salt + password));
    }

    public static String getRandomPassword() {
        return RandomStringUtils.randomAlphanumeric(8);
    }
}
