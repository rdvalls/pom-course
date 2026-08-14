package org.example.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserApiTest {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getUserByIdReturnsCorrectData() {
        given()
        .when()
            .get("/users/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("username", equalTo("Bret"));
    }

    @Test
    public void getUserAddressReturnsCorrectCity() {
        given()
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("address.city", equalTo("Gwenborough"));
    }

    @Test
    public void getNonExistentUserReturns404() {
        given()
                .when()
                .get("/users/999")
                .then()
                .statusCode(404);

    }
}
