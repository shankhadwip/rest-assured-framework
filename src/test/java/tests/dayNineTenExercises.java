package tests;
import static io.restassured.RestAssured.given;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class dayNineTenExercises {
	
	private RequestSpecification spec;
	
	@Test
	public void exerciseOne() {
		given().auth().basic("postman", "password").when().get("https://postman-echo.com/basic-auth").
		then().statusCode(200).body("authenticated", equalTo(true));
	}
	
	@BeforeClass
	public void specBuildToken() {
		
		Map<String, Object> loginBody = new HashMap<>();
		loginBody.put("email", "eve.holt@reqres.in");
		loginBody.put("password", "cityslicka");
		
		
		String token = given()
							.baseUri("https://reqres.in").header("x-api-key", "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG").contentType(ContentType.JSON)
        .body(loginBody).when().post("/api/login").then().statusCode(200).extract().path("token");
		
		assertNotNull(token);
		assertTrue(token.length()>5);
		System.out.println("Spec ready with token: " + token);
		
		spec = new RequestSpecBuilder()
		.setBaseUri("https://reqres.in")
		.addHeader("Authorization", "Bearer "+ token)
		.addHeader("x-api-key", "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG")
		.setContentType(ContentType.JSON)
		.build();
		
		System.out.println("Build is done: all tests are ready");
		
	}
	@Test
	public void getWithSpec() {
		given().
			spec(spec).
			pathParam("id",1).
		when().
			get("/api/users/{id}").
		then().
			statusCode(200).
			body("data.id", equalTo(1)).
			body("data.first_name", equalTo("George"));
		
		System.out.println("Get passed: id and first name asserted");
		
			given().spec(spec).queryParam("page", 2).
					when().get("api/users").
			then().statusCode(200).body("page", equalTo(2)).body("total", equalTo(12));
		
		
		System.out.println("page and total is asserted");
		
		given().
			spec(spec).
		when().
			get("api/users/23").
		then().
			statusCode(404);
		
		System.out.println("user does not exist");
			
			
	}
	
	@Test
	public void postWithSpec() {
		Map<String, Object> body = new HashMap<>();
		body.put("name", "Arthur Morgan");
		body.put("job", "social worker");
		
		String id = given().spec(spec).body(body)
		.when().post("api/users").then().statusCode(201).body("name", equalTo("Arthur Morgan")).extract().path("id");
		
	System.out.println("extracted id: " + id);
	
	
	// delete user
	
	    given()
	        .spec(spec)
	        .pathParam("id", 2)
	    .when()
	        .delete("/api/users/{id}")
	    .then()
	        .statusCode(204);

	    System.out.println("User deleted — 204 confirmed");
	    
	}
	@Test
	public void chainWithSpec() {
		String firstNameBefore = given().spec(spec).when().get("/api/users/3").then()
				.statusCode(200).extract().path("data.first_name");
		System.out.println("firstName before update: "+ firstNameBefore);

		
		//update first name
		
		Map <String, Object> newBody = new HashMap<>();
		newBody.put("name", "Garry");
		newBody.put("job", "worker");
		String nameAfter = given().spec(spec).body(newBody).
		when().put("/api/users/3").then().statusCode(200).body("name", equalTo("Garry")).extract().path("name");
		System.out.println("name after update: " + nameAfter);
		
		 // GET again — actual network call to verify id is still 3 after PUT
	    given()
	        .spec(spec)
	    .when()
	        .get("/api/users/3")
	    .then()
	        .statusCode(200)
	        .body("data.id", equalTo(3))          // real validation from server
	        .body("data.first_name", notNullValue()); // user still exists

	    System.out.println("ID confirmed still 3 after PUT — actual server validation");
		
		//delete user
		
		given().spec(spec).when().delete("/api/users/3").then().statusCode(204);
	}
}
