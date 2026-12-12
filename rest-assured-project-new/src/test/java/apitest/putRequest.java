package apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class putRequest {

    @Test
    public void updatePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        
        String requestBody = "{\n" +
            "    \"id\": 1,\n" +
            "    \"title\": \"Updated Post Title\",\n" +
            "    \"body\": \"Updated post content\",\n" +
            "    \"userId\": 1\n" +
            "}";
        
        Response response = RestAssured
            .given()
            .header("Content-Type", "application/json")
            .body(requestBody)
            .when()
            .put("/posts/1")
            .then()
            .extract().response();
        
        System.out.println("PUT Response:");
        System.out.println(response.getBody().asPrettyString());
        
        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("title"), "Updated Post Title");
        
        System.out.println("PUT Request passed successfully.");
    }
}