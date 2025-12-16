package config;

public class TestConfig {

    public static final String BASE_URL =
            System.getProperty("base.url", "http://3.68.165.45");

    public static final int THREAD_COUNT =
            Integer.parseInt(System.getProperty("threads", "3"));
}