package controllers;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public abstract class BaseController {

    protected RequestSpecification request() {
        return RestAssured
                .given()
                .baseUri(TestConfig.BASE_URL)
                .accept("*/*")
                .log().ifValidationFails();
    }
}