package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ProjectConfig {

    private static final Properties PROPS = new Properties();

    static {
        String env = System.getProperty("env", "default");
        load("config/default.properties");
        if (!"default".equals(env)) load("config/" + env + ".properties");
    }

    private static void load(String name) {
        try (InputStream in = ProjectConfig.class.getClassLoader().getResourceAsStream(name)) {
            if (in == null) throw new IllegalStateException(name + " not found on classpath");
            PROPS.load(in);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ProjectConfig() {
    }

    /* -D<key>=<value> wins over the file — same merge order Owner gives system:properties. */
    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }
}
