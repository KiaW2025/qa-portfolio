package apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class deletePost {

    @Test
    public void deletePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        Response response = RestAssured
            .given()
            .when()
            .delete("/posts/1")
            .then()
            .extract().response();
        
        System.out.println("DELETE Response code: " + response.getStatusCode());
        
        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200);
        
        System.out.println("DELETE Request passed successfully.");
    }
}