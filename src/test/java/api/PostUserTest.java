package api;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PostUserTest extends BaseTest {

    public void postMethod() {
        String requeString = """
                {
                "FirstName":"JsonPath",
                "LastName":"Configuration",
                "Userid":1
                }
                """;
        Response response = RestAssured
                .given()
                .spec(requestSpec)
                .when()
                .body(requeString)
                .post("/posts");
        response.then().statusCode(200);
        System.out.println("StatusCode" + response.getStatusCode());
    }
}
