package api;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderCreateTest extends BaseTest {

    @DataProvider(name = "userData")
    public Object[][] getUserData() {

        return new Object[][] {
                {"Ravi", "Tester"},
                {"John", "Developer"},
                {"David", "Manager"}
        };
    }

    @Test(dataProvider = "userData")
    public void createUser(String name, String job) {

        Response response = RestAssured
                .given()
                .spec(requestSpec)
                .body(
                        "{"
                        + "\"name\":\"" + name + "\","
                        + "\"job\":\"" + job + "\""
                        + "}"
                )
                .when()
                .post("/users");

        System.out.println("Name: " + name);
        System.out.println("Job: " + job);
        System.out.println("Status: " + response.getStatusCode());

        response.then()
                .statusCode(201);
    }
}