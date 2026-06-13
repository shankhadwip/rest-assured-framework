package tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.testng.Assert.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class day11 {
	
    	 private static final String API_KEY = "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG";
	    private RequestSpecification requestSpec;
	    private ResponseSpecification responseSpec;
	    private ResponseSpecification createdSpec; 

	  @BeforeClass
	    public void setup() {

	        // fetch token
	        Map<String, Object> loginBody = new HashMap<>();
	        loginBody.put("email", "eve.holt@reqres.in");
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

	        // build request spec
	        requestSpec = new RequestSpecBuilder()
	            .setBaseUri("https://reqres.in")
	            .addHeader("x-api-key", API_KEY)
	            .addHeader("Authorization", "Bearer " + token)
	            .setContentType(ContentType.JSON)
	            .build();
	        responseSpec = new ResponseSpecBuilder()
	        		.expectStatusCode(200)
	        		.expectContentType(ContentType.JSON)
	        		.build();
	        createdSpec = new ResponseSpecBuilder()
	        		.expectStatusCode(201)
	        		.expectContentType(ContentType.JSON)
	        		.build();

	        System.out.println("Specs ready");

	  }
	        @Test
	        public void getOneUser() {
	        	given().spec(requestSpec).when().get("/api/users/1").then().spec(responseSpec)                      // 200 + contentType
	            .body("data.id",         equalTo(1))         // extra assertion on top
	            .body("data.first_name", equalTo("George"));;
	        }
	        @Test
	        public void getUserPageQueryParam() {
	        	given().spec(requestSpec).queryParam("page", 2).when().get("/api/users").then().spec(responseSpec).body("page",equalTo(2)).
	        			body("total", equalTo(12));
	        }
	        @Test
	         public void createUser() {
	        	 Map<String, Object> body = new HashMap<>();
	             body.put("name", "morpheus");
	             body.put("job",  "leader");
	             
	             given().spec(requestSpec).body(body).when().post("/api/users").then()
	             .spec(createdSpec).body("name", equalTo("morpheus")).body("id",notNullValue());
	             System.out.println("createUser passed");
	        }

	        
	        
	         
}
