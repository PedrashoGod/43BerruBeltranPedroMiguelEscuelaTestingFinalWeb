package utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;

public class TestConfig {

    private final EnvironmentVariables env;

    public TestConfig(EnvironmentVariables env) {
        this.env = env;
    }

    public String baseUrl() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.url");
    }

    public String validUser() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.valid.username");
    }

    public String validPass() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.valid.password");
    }

    public String invalidUser() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.invalid.username");
    }

    public String invalidPass() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.invalid.password");
    }

    public String emptyUser() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.empty.username");
    }

    public String emptyPass() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.empty.password");
    }

    public String lockedUser() {
        return EnvironmentSpecificConfiguration.from(env)
                .getProperty("saucedemo.locked.username");
    }
}