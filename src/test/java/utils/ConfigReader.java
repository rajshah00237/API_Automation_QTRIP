package utils;

import java.util.Properties;
import java.io.InputStream;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();

            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException("config.properties NOT FOUND in classpath");
            }

            prop.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Config load failed", e);
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}