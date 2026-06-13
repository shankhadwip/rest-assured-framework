package tests;
import io.restassured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;

import org.testng.*;
import org.testng.annotations.*;

public class UserApiTest {

	@Test
//	public void getUserTest() 
	public void getAllUserTest()
//	{
//		Response restassured = RestAssured.get("https://jsonplaceholder.typicode.com/users/1");
//		System.out.println("Satus Code: " + restassured.getStatusCode());
//		System.out.println("Response Body: "+ restassured.getBody().asString());
//		Assert.assertEquals(restassured.getStatusCode(), 200);
//	}
	{
		RestAssured.given()
		.when().get("https://jsonplaceholder.typicode.com/users") //fr all user
//		.get("https://jsonplaceholder.typicode.com/users/1") --------- this for a specific user
		.then()
		.statusCode(200)
//		.body("name", equalTo("Leanne Graham"))
//		.body("email", equalTo("Sincere@april.biz"))
//	    .body("address.city", equalTo("Gwenborough"))
//	    .body("company.name", equalTo("Romaguera-Crona"))
		.body("size()", equalTo(10))
		.body("[0].name", equalTo("Leanne Graham"))
		.body("[1].name", equalTo("Ervin Howell"));
		
	}
	@Test
	public void getUserNameTest() {
		String name = RestAssured.given().when()
		.get("https://jsonplaceholder.typicode.com/users/2")
		.then()
		.statusCode(200)
		.extract()
		.path("name");
		System.out.println("Extracted Name: " + name);
	}
//	@Test
//	public void dayThreeExercise1() {
//		
//		RestAssured.given()
//		.baseUri("https://jsonplaceholder.typicode.com")
//		.pathParam("userId", 1)
//		.queryParam("_limit", 5).when()
//		.get("/users/{userId}/posts")
//		.then()
//		.statusCode(200)
//		.body("size()", equalTo(5));
//		
//
//	}@Test
//	public void dayThreeExercise2() {	
//		 RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
//		.pathParam("id", 7)
//		.get("/posts/{id}")
//		.then()
//		.statusCode(200)
//		.body("id",equalTo(7));
//		
//	}@Test
//	public void dayThreExercise3() {
//		RestAssured.given()
//		.baseUri("https://jsonplaceholder.typicode.com")
//		.contentType(ContentType.JSON)
//		.when().post("/posts")
//		.then()
//		.statusCode(201);
//	}
	
}
