package com.vito.akunkeuangan.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordHashUtil {

    public static boolean passwordsMatch(String passwordReq,String passwordHashed){
        if(passwordReq.equals(passwordHashed)){
            return true;
        }
        return false;
    }
    public static String hashPassword(String password) {
        try {
            // Menggunakan SHA-1 untuk hashing
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] passwordBytes = password.getBytes(StandardCharsets.UTF_8);
            byte[] hashedBytes = digest.digest(passwordBytes);

            // Mengonversi byte array ke string hex
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashedBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}

