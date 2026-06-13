package tests;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.*;

import java.util.List;

import static io.restassured.RestAssured.given;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class dayFive {

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}
	@Test
	public void extractSingleValue() {
		int userId = given().pathParam("id", 1).when().get("/posts/{id}").then().statusCode(200).extract().path("userId");
		System.out.println("The userId is: "+  userId);
		assertTrue(userId>0);
		
	}
	@Test
    public void extractThenAssert() {
        String title = given()
            .pathParam("id", 1)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200)
        .extract()
            .path("title");
        assertNotNull(title);
        assertTrue(title.length()> 5);
        System.out.println("the title is: "+ title);
	}
	  @Test
	    public void extractNestedField() {
	        String city = given()
	            .pathParam("id", 1)
	        .when()
	            .get("/users/{id}")
	        .then()
	            .statusCode(200)
	        .extract()
	            .path("address.city");

	        System.out.println("City: " + city);
	        assertNotNull(city);
	    }
	  @Test 
	  public void extractListofTitles() {
		  List<String> titles = given().queryParam("userId", 1).when().get("/posts").then().statusCode(200).extract().path("title");
		  for(int i=0; i< titles.size(); i++){
			  System.out.println(" i -> "+ titles.get(i));
			  assertFalse(titles.isEmpty());
		  }
	  }
	  @Test 
	  public void extractANDChain() {
		  String requestBody = "{\"title\": \"chain test\", \"body\": \"testing\", \"userId\": 1 }";
		  int createdId = given().contentType(ContentType.JSON).body(requestBody).when()
				  .post("/posts").then()
		            .statusCode(201)
		            .extract()
		                .path("id");
		  System.out.println("Got id: "+ createdId);
		  
		  given().pathParam("id", createdId).when().get("/posts/{id}").then().statusCode(200).body("id", equalTo(createdId));
	  }
}
