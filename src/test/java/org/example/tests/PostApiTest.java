package org.example.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class PostApiTest {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void createPostReturnsCreatedResource() {
        Map<String, Object> newPost = new HashMap<>();
        newPost.put("title", "Mi primer post de prueba");
        newPost.put("body", "Contenido de prueba para el test de POST");
        newPost.put("userId", 1);

        given()
                .contentType(ContentType.JSON)
                .body(newPost)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Mi primer post de prueba"))
                .body("userId", equalTo(1))
                .body("id", notNullValue());
    }

    @Test
    public void updatePostChangesTitle() {
        Map<String, Object> updatedPost = new HashMap<>();
        updatedPost.put("title", "Título actualizado");

        given()
                .contentType(ContentType.JSON)
                .body(updatedPost)
                .when()
                .put("/posts/1")        // <- PUT en vez de POST, y a un post que ya existe (id 1)
                .then()
                .statusCode(200)        // <- 200, no 201, porque actualizas, no creas
                .body("title", equalTo("Título actualizado"));  // <- verificas el nuevo valor
    }

    @Test
    public void deletePostRemovesResource() {

        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }
}
