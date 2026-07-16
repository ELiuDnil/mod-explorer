package cn.selibert.common.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtil {

    public static String computeHash(String str){
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] digest = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("计算内容 hash 失败", e);
        }
    }

    public static String computeHash(String str1, String str2){
        String content = (str1 == null ? "" : str1) + "|" + (str2 == null ? "" : str2);
        return computeHash(content);
    }
}
