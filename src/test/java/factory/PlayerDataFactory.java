package factory;

import com.github.javafaker.Faker;

import java.util.Locale;

public class PlayerDataFactory {

    private static final Faker faker = new Faker(new Locale("en"));

    private PlayerDataFactory() {
    }

    public static String login() {
        return "login_" + faker.number().digits(8);
    }

    public static String screenName() {
        return "screen_" + faker.number().digits(8);
    }

    public static String password() {
        return "Password" + faker.number().numberBetween(1, 9);
    }

    public static String gender() {
        return faker.options().option("male", "female");
    }

    public static int age() {
        return faker.number().numberBetween(18, 60);
    }
}