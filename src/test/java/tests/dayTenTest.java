package tests;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertTrue;

public class dayTenTest {

	
	private static String apiKey = "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG";
	private RequestSpecification spec;
	@BeforeClass
	public void setup() {
		Map<String, Object> loginBody = new HashMap<>();
		loginBody.put("email", "eve.holt@reqres.in");
		loginBody.put("password", "cityslicka");
		
	     String token = given()
	             .baseUri("https://reqres.in")
	             .header("x-api-key", apiKey)
	             .contentType(ContentType.JSON)
	             .body(loginBody)
	         .when()
	             .post("/api/login")
	         .then()
//	         	  .log().all()
	             .statusCode(200)
	         .extract()
	             .path("token");

	         System.out.println("Token fetched: " + token);
		
		spec = new RequestSpecBuilder()
				.setBaseUri("https://reqres.in")
				.addHeader("Authorization", "Bearer " + token)
				.addHeader("x-api-key", apiKey)
				.setContentType(ContentType.JSON)
				.build();
			System.out.println("Build is done: all tests are ready");
				
		
	}
	
	@Test
	public void getUser() {
		given().spec(spec)
		.when().get("/api/users/2")
		.then().statusCode(200).body("data.id", equalTo(2)).body("data.first_name", equalTo("Janet"));
	}
	@Test
	public void getUsers() {
		List<Object> data =	given()
			.spec(spec)
		.when()
			.get("/api/users")
		.then()
			.statusCode(200)
			.body("page", equalTo(1))
			.extract().path("data");
		System.out.println("Size: " + data.size());
		assertTrue(data.size()> 0);
		
	}
	@Test
	public void createUser() {
		 Map<String, Object> body = new HashMap<>();
	        body.put("name", "morpheus");
	        body.put("job",  "leader");
	        given().spec(spec).body(body).when().post("/api/users").then().statusCode(201).body("name", equalTo("morpheus"))
            .body("id",   notNullValue());;
	        System.out.println("user created");
		
	}
	@Test
	public void updateUser() {
		Map<String, Object> body1 = new HashMap<>();
		body1.put("job",  "zion resident");
		given().spec(spec)
		.body(body1).when().put("/api/users/2")
		.then().statusCode(200).body("job", equalTo("zion resident"));
		System.out.println("user updated");
	}
	@Test
	public void deleteUser() {
		given()
			.spec(spec).when().delete("api/users/2").then().statusCode(204);
		System.out.println("User deleted");
	}
}
