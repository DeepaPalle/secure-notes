package com.app.util;

import org.mindrot.jbcrypt.BCrypt;

public class SecurityUtil {

    public static String hash(String plain) {
        return BCrypt.hashpw(plain, BCrypt.gensalt(12));
    }

    public static boolean verify(String plain, String hash) {
        return plain != null && hash != null && BCrypt.checkpw(plain, hash);
    }
}