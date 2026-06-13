package tests;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import models.Post;
public class PostApiTest {
	@Test
	public void createPostTest() {
		String RequestBody = "{\n" + "\"title\": \"Shankha Post\",\n" +
									"\"body\": \"this is my first POST reques\",\n" +
									"\"userId\": 1\n" +
									"}";

		given().contentType(ContentType.JSON).
		body(RequestBody).when().
		post("https://jsonplaceholder.typicode.com/posts").
		then().
		statusCode(201).
		body("title", equalTo("Shankha Post"));
	}
	
	@BeforeClass
	    public void setup() {
	        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	    }
	@Test
	public void postWithPOJO() {
		Post newPost = new Post();
		newPost.setTitle("pojo post");
		newPost.setBody("sent via pojo object");
		newPost.setUserId(1);
		
		Post Created= given().contentType(ContentType.JSON)
				.body(newPost).when().post("/posts").then()
				.statusCode(201).extract().as(Post.class);
		
		assertEquals(Created.getTitle(), "pojo post");
		assertEquals(Created.getUserId(),1);
		assertNotNull(Created.getId());
		System.out.println("Server gave is id: " + Created.getId());
				
	}
}
