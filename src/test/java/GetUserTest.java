package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserTest extends BaseTest {

    // ==============================
    // POSTS TESTS
    // ==============================

    @Test(priority = 1)
    public void getAllPosts() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test(priority = 2)
    public void getSinglePost() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", greaterThan(0))
                .body("title", notNullValue());
    }

    @Test(priority = 3)
    public void getInvalidPost() {

        given()
                .spec(requestSpec)
                .when()
                .get("/posts/99999")
                .then()
                .statusCode(404);
    }

    @Test(priority = 4)
    public void createPost() {

        String requestBody = """
                {
                  "title": "Test Title",
                  "body": "Test Body",
                  "userId": 1
                }
                """;

        given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Test Title"))
                .body("id", notNullValue());
    }

    @Test(priority = 5)
    public void updatePostPut() {

        String requestBody = """
                {
                  "id": 1,
                  "title": "Updated Title",
                  "body": "Updated Body",
                  "userId": 1
                }
                """;

        given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"));
    }

    @Test(priority = 6)
    public void updatePostPatch() {

        String requestBody = """
                {
                  "title": "Patched Title"
                }
                """;

        given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .patch("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("Patched Title"));
    }

    @Test(priority = 7)
    public void deletePost() {

        given()
                .spec(requestSpec)
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }

    // ==============================
    // USERS TESTS
    // ==============================

    @Test(priority = 8)
    public void getAllUsers() {

        given()
                .spec(requestSpec)
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test(priority = 9)
    public void getSingleUser() {

        given()
                .spec(requestSpec)
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("email", containsString("@"))
                .body("address.city", notNullValue())
                .body("address.geo.lat", notNullValue());
    }

    // ==============================
    // TODOS TESTS
    // ==============================

    @Test(priority = 10)
    public void getTodosByUserId() {

        given()
                .spec(requestSpec)
                .queryParam("userId", 1)
                .when()
                .get("/todos")
                .then()
                .statusCode(200)
                .body("userId", everyItem(equalTo(1)));
    }

    // ==============================
    // COMMENTS TESTS
    // ==============================

    @Test(priority = 11)
    public void getCommentsByPostId() {

        given()
                .spec(requestSpec)
                .queryParam("postId", 1)
                .when()
                .get("/comments")
                .then()
                .statusCode(200)
                .body("postId", everyItem(equalTo(1)));
    }
}