package tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
@ExtendWith(extentionForErJunit.class)
public class BaseTestJUnit{

    protected static final String API_KEY   = "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG";
    protected static final String FILE_PATH = "src/test/resources/testdata/students.xlsx";

    protected static RequestSpecification  requestSpec;
    protected static ResponseSpecification responseSpec;
    protected static ResponseSpecification createdSpec;

    @BeforeAll
    public static void setup() {

        Map<String, Object> loginBody = new HashMap<>();
        loginBody.put("email",    "eve.holt@reqres.in");
        loginBody.put("password", "cityslicka");

        String token = given()
            .baseUri("https://reqres.in")
            .header("x-api-key", API_KEY)
            .contentType(ContentType.JSON)
            .body(loginBody)
        .when()
            .post("/api/login")
        .then()
            .statusCode(200)
        .extract()
            .path("token");

        System.out.println("Token: " + token);

        requestSpec = new RequestSpecBuilder()
            .setBaseUri("https://reqres.in")
            .addHeader("x-api-key", API_KEY)
            .addHeader("Authorization", "Bearer " + token)
            .setContentType(ContentType.JSON)
            .addFilter(new ErrorLoggingFilter())
            .build();

        responseSpec = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .expectContentType(ContentType.JSON)
            .build();

        createdSpec = new ResponseSpecBuilder()
            .expectStatusCode(201)
            .expectContentType(ContentType.JSON)
            .build();

        System.out.println("✅ All specs ready — tests can begin");
    }
}