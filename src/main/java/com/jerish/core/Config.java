package com.jerish.core;

import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties props = new Properties();

    static {
        try {
            // Load base config
            InputStream baseStream =
                    Config.class.getClassLoader().getResourceAsStream("config.properties");

            if (baseStream == null)
                throw new RuntimeException("config.properties not found");

            props.load(baseStream);

            // Get environment (priority: CLI > config file > default)
            String env = System.getProperty(
                    "env",
                    props.getProperty("environment", "qa")
            );

            // Load environment-specific file
            InputStream envStream =
                    Config.class.getClassLoader().getResourceAsStream(env + ".properties");

            if (envStream == null)
                throw new RuntimeException(env + ".properties not found");

            props.load(envStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config files", e);
        }
    }

    public static String get(String key) {
        return System.getProperty(key, props.getProperty(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}