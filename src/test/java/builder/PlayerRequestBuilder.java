package builder;

import factory.PlayerDataFactory;

import java.util.HashMap;
import java.util.Map;

public class PlayerRequestBuilder {

    private final Map<String, Object> params = new HashMap<>();

    public PlayerRequestBuilder() {
        params.put("login", PlayerDataFactory.login());
        params.put("screenName", PlayerDataFactory.screenName());
        params.put("password", PlayerDataFactory.password());
        params.put("gender", PlayerDataFactory.gender());
        params.put("age", PlayerDataFactory.age());
        params.put("role", "user");
    }

    public PlayerRequestBuilder withLogin(String login) {
        params.put("login", login);
        return this;
    }

    public PlayerRequestBuilder withScreenName(String screenName) {
        params.put("screenName", screenName);
        return this;
    }

    public PlayerRequestBuilder withPassword(String password) {
        params.put("password", password);
        return this;
    }

    public PlayerRequestBuilder withGender(String gender) {
        params.put("gender", gender);
        return this;
    }

    public PlayerRequestBuilder withAge(int age) {
        params.put("age", age);
        return this;
    }

    public PlayerRequestBuilder withRole(String role) {
        params.put("role", role);
        return this;
    }

    public Map<String, Object> build() {
        return params;
    }
}