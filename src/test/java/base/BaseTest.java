package base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseTest {

    protected RequestSpecification requestSpec; // creates a variable that will hold our common request configuration.
    protected ResponseSpecification responseSpec;

    public BaseTest() {

        requestSpec = new RequestSpecBuilder()   //creates a builder for the request specification.
                .setBaseUri("https://jsonplaceholder.typicode.com")
                .setContentType("application/json")
                .build(); //creates the actual RequestSpecification.

        responseSpec = new ResponseSpecBuilder()
                .expectContentType("application/json; charset=utf-8")
                .build();

}
}
