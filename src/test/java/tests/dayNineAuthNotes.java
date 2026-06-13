package tests;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertNotNull;

import java.util.HashMap;
import java.util.Map;
public class dayNineAuthNotes {

	@Test
	public void basicAuthfails() {
		 given()
		    .when()
		        .get("https://postman-echo.com/basic-auth")
		    .then()
		        .statusCode(401);  // unauthorized

		    System.out.println("Without auth: 401 confirmed");
	}
	@Test
	public void basicAuthSuccess() {
		given().auth().basic("postman", "password") //basic auth
		.when()
			.get("https://postman-echo.com/basic-auth")
			.then()
				.statusCode(200).body("authenticated", equalTo(true));
		System.out.println("Authentication was successful");
			}
	@Test
	public void firstTokenThenAuth() {
		Map<String, Object> requestBody = new HashMap<>();
		requestBody.put("email", "eve.holt@reqres.in");
		requestBody.put("password", "cityslicka");
		// extract token by logging in with creds
	String token =	given().contentType(ContentType.JSON)
		.baseUri("https://reqres.in")
		.header("x-api-key", "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG")
		.body(requestBody)
		.when()
			.post("/api/login")
		.then()
			.statusCode(200)
			.extract()
				.path("token");
	System.out.println("Got token: " + token);
    assertNotNull(token);

	//use this token to test authorization with auth().oauth2() and manually adding a header
	
	given().baseUri("https://reqres.in").header("Authorization", "Bearer " + token)
										.header("x-api-key", "free_user_3CrctoTb9O5WPiE8j77Pcq3cJbG")
										//.auth().oauth2(token) -- this is not commonly used but good to know
											.when().get("/api/users/2").then().statusCode(200)
												.body("data.id" , equalTo(2));

    System.out.println("Authenticated request passed");
	}
}
