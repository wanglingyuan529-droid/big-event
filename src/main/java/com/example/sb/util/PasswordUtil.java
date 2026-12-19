package com.example.sb.util;

import java.nio.charset.StandardCharsets;
import org.springframework.util.DigestUtils;

public final class PasswordUtil {
    private PasswordUtil() {}

    public static String md5(String password) {
        return DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
    }
}