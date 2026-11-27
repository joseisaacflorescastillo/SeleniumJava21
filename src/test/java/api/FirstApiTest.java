package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FirstApiTest {

    @BeforeClass
    public void setUpApi() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        RestAssured.basePath = "/posts";
    }

    @Test
    public void getPostByIdShouldReturnOkAndExpectedFields() {
        given()
                .accept(ContentType.JSON)
                .when()
                .get("/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("userId", notNullValue())
                .body("title", not(emptyString()));
    }

    @Test
    public void createPostShouldReturnCreatedAndEchoData() {
        String requestBody = """
                {
                  "title": "Prueba REST Assured Java 21",
                  "body": "Validando creación de recurso con TestNG",
                  "userId": 1
                }
                """;

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .accept(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post()
                        .then()
                        .statusCode(201)
                        .contentType(ContentType.JSON)
                        .body("title", equalTo("Prueba REST Assured Java 21"))
                        .body("userId", equalTo(1))
                        .extract()
                        .response();

        int createdId = response.jsonPath().getInt("id");
        Assert.assertTrue(createdId > 0, "El ID generado debe ser mayor que 0");
    }
}
