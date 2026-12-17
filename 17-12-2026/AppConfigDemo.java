
class AppConfig {

    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Configuration Initialized");
    }

    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean isVersionSupported(String checkVersion) {
        return version.equals(checkVersion);
    }
}

public class AppConfigDemo {
    public static void main(String[] args) {

        AppConfig.displayConfig();

        System.out.println();

        System.out.println("Version 2.0 Supported: " +
                AppConfig.isVersionSupported("2.0"));

        System.out.println("Version 3.0 Supported: " +
                AppConfig.isVersionSupported("3.0"));
    }
}
