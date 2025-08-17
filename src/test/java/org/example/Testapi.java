package org.example;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;


public class Testapi {

    @Test
    public void getAPI(){

        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test
    public void postAPI() {
        given()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"title\": \"foo\",\n" +
                        "  \"body\": \"bar\",\n" +
                        "  \"userId\": 1\n" +
                        "}").when()
                .post("https://jsonplaceholder.typicode.com/posts")
                .then().statusCode(201)
                .log().all();
    }
    @Test
    public void putAPI() {
        given()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"id\": 1,\n" +
                        "  \"title\": \"foo\",\n" +
                        "  \"body\": \"bar\",\n" +
                        "  \"userId\": 1\n" +
                        "}").when()
                .put("https://jsonplaceholder.typicode.com/posts/1")
                .then().statusCode(200)
                .log().all();
    }
    @Test
    public void deleteAPI() {
        given()
                .when()
                .delete("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200)
                .log().all();
    }
}
