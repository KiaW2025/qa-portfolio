package apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class postRequest {

    @Test
    public void createPost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        String requestBody = "{\n" +
            "    \"title\": \"RestAssured Post\",\n" +
            "    \"body\": \"This is a test post\",\n" +
            "    \"userId\": 1\n" +
            "}";
        
        Response response = RestAssured
            .given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .when()
            .post("/posts")
            .then()
            .extract().response();
        
        System.out.println("POST Response:");
        System.out.println(response.getBody().asPrettyString());
        
        // Assertions
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertNotNull(response.jsonPath().getInt("id"));
        
        System.out.println("POST Request passed successfully.");
    }
}