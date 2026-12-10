
package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetUserTest {

    @Test

    public void getSingleUser() {
 
        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users/1");
      //to print the nested json values
        String zipcodeAddress = response.jsonPath().getString("address.zipcode");
        System.out.println("Zip Code:"+zipcodeAddress);
        String cityAddress = response.jsonPath().getString("address.city");
        System.out.println("City Address:"+cityAddress);

    }
}
