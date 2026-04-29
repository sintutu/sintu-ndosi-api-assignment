package domain.config;

public class Secrets {

  private static final boolean DEBUG =
      Boolean.parseBoolean(System.getenv().getOrDefault("CONFIG_DEBUG", "false"));

  public static String getAdminEmail() {
    return get("API_ADMIN_EMAIL");
  }

  public static String getAdminPassword() {
    return get("API_ADMIN_PASSWORD");
  }

  private static String get(String key) {

    // 1️⃣ Environment variables
    String value = System.getenv(key);
    if (isValid(value)) {
      debug(key, "ENV");
      return value;
    }

    // 2️⃣ JVM system properties
    value = System.getProperty(key);
    if (isValid(value)) {
      debug(key, "JVM");
      return value;
    }

    // 3️⃣ .env file
    value = DotenvLoader.get(key);
    if (isValid(value)) {
      debug(key, ".env");
      return value;
    }

    throw new RuntimeException("Missing configuration for key: " + key);
  }

  private static boolean isValid(String value) {
    return value != null && !value.isBlank();
  }

  private static void debug(String key, String source) {
    if (DEBUG) {
      System.out.println("[CONFIG] " + key + " loaded from " + source);
    }
  }
}
