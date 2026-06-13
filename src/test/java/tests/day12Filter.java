package tests;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



import java.util.HashMap;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class day12Filter {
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
//	            .addFilter(new RequestLoggingFilter())    // this is for first run
//	            .addFilter(new ResponseLoggingFilter())   // this is for fist run as well
	            .addFilter(new ErrorLoggingFilter())     //this is for second run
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
	  public void getUser() {
		  given().spec(requestSpec).when().get("/api/users/1").then().spec(responseSpec)
		  .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
		  System.out.println("Got user 1");
		  System.out.println("Run passed -- nothing to log"); // this is for 2nd run
	  }
	  @Test
	  public void createUser() {
		  Map<String, Object> body = new HashMap<>();
		  body.put("name", "Halo");
		  body.put("job", "Gaming");
		  
		  
		 given().spec(requestSpec).body(body).when().post("/api/users").then().spec(createdSpec).body("name", equalTo("Halo"));
		 System.out.println("created user");
	  }
	  @Test
	  public void testFailureLog() {
		  Map<String, Object> body = new HashMap<>();
		  body.put("name", "Broski");
		  body.put("job", "Gaming");
		  
		  
		 given().spec(requestSpec).body(body).when().post("/api/users").then().spec(createdSpec).body("name", equalTo("Halo"));
		 System.out.println("logging failure with a faulty test");
	  }
	  
	  //schema validate for wrong structure
	  
	  @Test
	  public void schemaValidationForGetUser() {
		  given().spec(requestSpec).when().get("/api/users/1").then().spec(responseSpec).
		  body("data.id",instanceOf(Integer.class)).body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
	  }
	  
	  	

}
