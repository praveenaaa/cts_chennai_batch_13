package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        try {
            File configFile =
                    new File("src/test/resource/config.properties");
            FileInputStream fis =
                    new FileInputStream(configFile);

            properties = new Properties();
            properties.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Read value from config.properties using key
     * Example: ConfigReader.get("url")
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }
}