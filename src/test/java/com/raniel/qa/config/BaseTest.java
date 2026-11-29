
package com.raniel.qa.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    protected static RequestSpecification requestSpecification;

    @BeforeAll
    public static void setup() {

        // Configure the API base URL
        RestAssured.baseURI = "https://dummyjson.com";

        // Configure default request settings
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(RestAssured.baseURI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();

        // Log request and response details only when validation fails
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
