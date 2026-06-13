package tests;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertNotNull;

import org.testng.annotations.*;
import org.testng.asserts.*;


public class deletePattern {

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}
	@Test
	public void basicDeleteAndAssertEmpty() {
		given()
		.pathParam("id",1)
		.when()
		.delete("/posts/{id}")
		.then()
		.statusCode(200)
		.body(equalTo("{}"));
	}
	 @Test
	    public void deleteAndExtract() {
	        String response = given()
	            .pathParam("id", 1)
	        .when()
	            .delete("/posts/{id}")
	        .then()
	            .statusCode(200)
	        .extract()
	            .asString();

	        System.out.println("Delete response: " + response);
	        assertNotNull(response);
	    }
	 @Test 
	 public void confirmExistThenDelete() {
		 //confirm exist
		 given().
		 pathParam("id",1)
		 .when()
		 .get("/posts/{id}")
		 .then()
		 .statusCode(200)
		 .body("id", equalTo(1));
		 System.out.println("Post exists");
		// Delete 
		 given()
		 .pathParam("id",1)
		 .when()
		 .delete("/posts/{id}")
		 .then()
		 .statusCode(200);
		 //extract and confirm delete
		 String response = given()
		            .pathParam("id", 1)
		        .when()
		            .get("/posts/{id}")
		        .then()
		            .extract().asString();
		 System.out.println("Response after delete: " + response);
	 }
}
