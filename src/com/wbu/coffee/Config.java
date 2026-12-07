package com.wbu.coffee;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                PROPS.load(is);
            }
        } catch (IOException e) {
            System.err.println("[WARN] 读取config.properties失败");
        }
    }

    public static String get(String key) {
        String env = System.getenv(key);
        if (env != null) {
            env = env.replace(".", "_");
        }
        // JDK8 替换 !env.isBlank()
        if (env != null && !env.trim().isEmpty()) {
            return env;
        }
        return PROPS.getProperty(key, "");
    }

    public static int getInt(String key, int def) {
        String v = get(key);
        try {
            return Integer.parseInt(v);
        } catch (Exception e) {
            return def;
        }
    }

    public static boolean getBoolean(String key, boolean def) {
        String v = get(key);
        // JDK8 替换 v.isBlank()
        if (v == null || v.trim().isEmpty()) {
            return def;
        }
        return Boolean.parseBoolean(v);
    }

    public static String maskKey(String key) {
        if (key == null || key.length() < 8) {
            return "(未配置)";
        }
        return key.substring(0, 4) + "*****";
    }
}
