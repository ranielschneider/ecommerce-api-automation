package com.raniel.qa.tests.products;

import com.raniel.qa.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductTest extends BaseTest {

    @Test
    public void shouldReturnAllProducts() {

        given()
                .spec(requestSpecification)
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .body("products", not(empty()))
                .body("products.size()", greaterThan(0));
    }

    @Test
    public void shouldReturnProductById() {

        given()
                .spec(requestSpecification)
                .when()
                .get("/products/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", not(emptyString()))
                .body("price", greaterThan(0f));
    }

    @Test
    public void shouldReturn404ForNonExistingProduct() {

        given()
                .spec(requestSpecification)
                .when()
                .get("/products/999999")
                .then()
                .statusCode(404);
    }
}
