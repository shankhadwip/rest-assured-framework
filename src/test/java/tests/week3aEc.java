package tests;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.specification.RequestSpecification;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

public class week3aEc {
	
	//required 
	 private static final String API_KEY = "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG";
	 private RequestSpecification requestSpec;
	 private ResponseSpecification responseSpec;
	 private ResponseSpecification createdSpec;
	
	// we need to set up first
	
	@BeforeClass
	public void setup()
	{
		
	//Let us get the token first
	
	Map<String, Object> loginBody = new HashMap<>();
	loginBody.put("email", "eve.holt@reqres.in");
	loginBody.put("password", "cityslicka");
	
	String token = given().baseUri("https://reqres.in").header("x-api-key", API_KEY).body(loginBody)
				   .contentType(ContentType.JSON)
					.when().post("/api/login").then().statusCode(200).extract().path("token");
	System.out.println("The token is generated: "+ token);
	
	assertNotNull(token);
	
	requestSpec = new RequestSpecBuilder()
			.setBaseUri("https://reqres.in")
			.addHeader("Authorization", "Bearer " + token)
			.setContentType(ContentType.JSON)
			.addHeader("x-api-key", API_KEY)
			.addFilter(new ErrorLoggingFilter())
			.build();
	responseSpec = new ResponseSpecBuilder()
			.expectStatusCode(200)
			.expectContentType(ContentType.JSON)
			.build();
	
	createdSpec = new ResponseSpecBuilder()
			.expectContentType(ContentType.JSON)
			.expectStatusCode(201)
			.build();
			
}
	
	@Test
	public void validateStructureAndgetUser() {
		
		//get a user and validate Schema
		given().spec(requestSpec).when()
		.get("/api/users/1").then().spec(responseSpec).body(matchesJsonSchemaInClasspath("schemas/user-schema.json")).
		body("data.first_name", equalTo("George")).body("data.email", containsString("@reqres.in"));
		
		System.out.println("Got user and schema validated");
		
		//get all users for a page and validate list Schema
		given().spec(requestSpec).when()
		.get("/api/users?page=1").then().spec(responseSpec).body(matchesJsonSchemaInClasspath("schemas/user-list-schema.json")).
		body("page", equalTo(1)).body("total", equalTo(12)).body("data.size()", equalTo(6));
		
		System.out.println("Got users for a page and list schema validated");
	}
	@Test
	public void fulChain() {
		//create a user
		Map<String, Object> body = new HashMap<>();
		body.put("name", "Hayley");
		body.put("job", "Gooner");
		
		String id = given().spec(requestSpec).body(body).when()
		.post("/api/users").then().spec(createdSpec).body("name",equalTo("Hayley")).extract().path("id");
		
		System.out.println("Got id: " + id);
		
		// get user with id 1
		given().spec(requestSpec).when()
		.get("/api/users/1").then().spec(responseSpec).body(matchesJsonSchemaInClasspath("schemas/user-schema.json")).
		body("data.first_name", equalTo("George"));
		
		System.out.println("Validated user with first_name George");
		
		//update body and assert name change
		
		Map<String, Object> bodyPut = new HashMap<>();
		bodyPut.put("name", "Hudson");
		bodyPut.put("job", "Gooner");
		
		
		given().spec(requestSpec).body(bodyPut).when()
				.put("/api/users/2").then().spec(responseSpec).body("name",equalTo("Hudson"));
		
		System.out.println("Users/2 name updated to hudson");
		
		//delete user
		
		given().spec(requestSpec).when().delete("api/users/2").then().statusCode(204);
		
		System.out.println("user deleted");
		
		
	}
	
}