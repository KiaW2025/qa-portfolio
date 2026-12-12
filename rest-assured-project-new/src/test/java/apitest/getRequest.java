package apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class getRequest {

    @Test
    public void getPost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        Response response = RestAssured
            .given()
            .when()
            .get("/posts/1")
            .then()
            .extract().response();
        
        System.out.println("GET Response:");
        System.out.println(response.getBody().asPrettyString());
        
        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
        
        System.out.println("GET Request passed successfully.");
    }
}