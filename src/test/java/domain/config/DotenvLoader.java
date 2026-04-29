package domain.config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

class DotenvLoader {

  private static final Map<String, String> ENV_FILE_VALUES = loadDotenv();

  private static Map<String, String> loadDotenv() {
    Map<String, String> values = new HashMap<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(".env"))) {
      String line;

      while ((line = reader.readLine()) != null) {
        line = line.trim();

        if (line.isEmpty() || line.startsWith("#")) continue;

        String[] parts = line.split("=", 2);

        if (parts.length == 2) {
          values.put(parts[0].trim(), parts[1].trim());
        }
      }

    } catch (IOException ignored) {
      // .env optional
    }

    return values;
  }

  static String get(String key) {
    return ENV_FILE_VALUES.get(key);
  }
}
