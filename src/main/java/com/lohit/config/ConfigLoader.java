package com.lohit.config;

import java.io.InputStream;

import org.yaml.snakeyaml.Yaml;

public class ConfigLoader {

    public static AppConfig load() {

        try (InputStream input = ConfigLoader.class
                .getClassLoader()
                .getResourceAsStream("application.yaml")) {

            if (input == null) {
                throw new RuntimeException("application.yaml not found in classpath");
            }

            Yaml yaml = new Yaml();
            return yaml.loadAs(input, AppConfig.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }
}
