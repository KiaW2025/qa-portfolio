# REST Assured API Tests

This Java project uses REST Assured and TestNG to exercise CRUD operations against the public JSONPlaceholder API. The suite sends requests to `https://jsonplaceholder.typicode.com` and runs without authentication. JSONPlaceholder simulates writes, so the tests validate each response without relying on changes persisting across requests.

## Run the suite

Install JDK 11 or newer and Maven. From the project root, with internet access, run:

```sh
mvn test
```

Maven Surefire runs the classes listed in [testng.xml](testng.xml). The tests print responses or status codes to the console, and Surefire writes reports to `target/surefire-reports/`.

## Implementation

[pom.xml](pom.xml) sets Java 11 as the compiler target and declares REST Assured 5.3.0, TestNG 7.7.1, JSON Path 5.3.0, and Jackson Databind 2.15.0. Maven Surefire 3.0.0-M7 is configured to run the TestNG suite.

The tests follow REST Assured's Given–When–Then request flow. Each test sets the base URI, prepares the request with `given()`, sends it with `when()`, and extracts the response with `then().extract().response()`. POST and PUT send inline JSON with the `Content-Type: application/json` header. TestNG checks the status codes and uses REST Assured's JSON Path support to read selected response fields.

| Operation | Request | Checks | Test class |
| --- | --- | --- | --- |
| Read a post | `GET /posts/1` | HTTP 200, `id` and `userId` both equal 1 | [getRequest](src/test/java/apitest/getRequest.java) |
| Create a post | `POST /posts` | HTTP 201 and a returned `id` readable as an integer | [postRequest](src/test/java/apitest/postRequest.java) |
| Update a post | `PUT /posts/1` | HTTP 200 and the returned title equals `Updated Post Title` | [putRequest](src/test/java/apitest/putRequest.java) |
| Delete a post | `DELETE /posts/1` | HTTP 200 | [deletePost](src/test/java/apitest/deletePost.java) |


