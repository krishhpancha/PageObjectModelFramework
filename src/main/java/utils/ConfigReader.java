package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;

    public static Properties getProperties() {

        try {
            prop = new Properties();

            String path =
                    System.getProperty("user.dir") + "/config.properties";

            FileInputStream file = new FileInputStream(path);

            prop.load(file);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return prop;
    }
}