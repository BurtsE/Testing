package mobile.config;

public final class TestConfig {

    private TestConfig() {
    }

    public static String appiumServerUrl() {
        return System.getProperty("appiumServerUrl", "http://127.0.0.1:4723");
    }

    public static String deviceName() {
        return System.getProperty("deviceName", "Android Emulator");
    }

    public static String platformVersion() {
        return System.getProperty("platformVersion", "");
    }

}
