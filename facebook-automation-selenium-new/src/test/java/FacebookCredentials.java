import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class FacebookCredentials {
    private static final Path CONFIG_FILE = Path.of("facebook-credentials.properties");

    private FacebookCredentials() {
    }

    static String require(String key) {
        Properties credentials = new Properties();
        try (Reader reader = Files.newBufferedReader(CONFIG_FILE)) {
            credentials.load(reader);
        } catch (IOException | IllegalArgumentException exception) {
            throw new IllegalStateException("Could not load local credentials from "
                    + CONFIG_FILE.toAbsolutePath());
        }

        String value = credentials.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + key + " in " + CONFIG_FILE);
        }
        return value;
    }
}
