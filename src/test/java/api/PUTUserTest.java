package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class PUTUserTest {

    @Test
    public void updateUser() {

        String requestBody = """
                {
                    "id": 1,
                    "title": "Updated Title",
                    "body": "Updated Body",
                    "userId": 1
                }
                """;

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .put("https://jsonplaceholder.typicode.com/posts/1");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().asPrettyString());

        response.then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"))
                .body("body", equalTo("Updated Body"))
                .body("userId", equalTo(1));

    }
}










    
    