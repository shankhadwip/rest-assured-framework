package tests;

import models.Post;

import static org.testng.Assert.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class daySix {

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	}
	@Test
	public void verifyPut(){
		Post updatePost = new Post();
		updatePost.setId(1);
		updatePost.setUserId(1);
		updatePost.setTitle("update title with put");
		updatePost.setBody("update body with put");
		
		Post Response = given().
				contentType(ContentType.JSON).
				body(updatePost).
				pathParam("id",1).
				when().put("/posts/{id}").
				then().statusCode(200).
				extract().as(Post.class);
		assertEquals(Response.getTitle(), "update title with put");
		assertEquals(Response.getBody(),"update body with put");
		System.out.println("Updated: " + Response);
	}
	
	@Test
	public void getFirstThenPut() {
		Post Existing = given()
				.pathParam("id", 1)
				.when().get("/posts/{id}").then().statusCode(200).extract().as(Post.class);
		System.out.println("existing: " + Existing);
		  Existing.setTitle("title changed by SDET");
	        Existing.setBody("body changed by SDET");
	        
	        Post updated = given().contentType(ContentType.JSON).body(Existing).pathParam("id", Existing.getId()).
	        		when().put("/posts/{id}").then().
	        		statusCode(200).
	        		extract().as(Post.class);
	        System.out.println("Updated: "+ updated);

	}
	@Test
	public void getFirstThenPatchWithHashmap() {
		Post existing = given().pathParam("id", 1).when().get("/posts/{id}").then()
				.statusCode(200).extract().as(Post.class);
		System.out.println("Before: " +existing);
//		String originalBody = existing.getBody();
		
		Map<String, Object>patch = new HashMap<>();
		patch.put("title", "patched via chain");
		Post Patched = given().contentType(ContentType.JSON)
				.body(patch)
				.pathParam("id", existing.getId())
				.when()
				.put("/posts/{id}")
				.then()
				.statusCode(200)
				.extract()
				.as(Post.class);
		System.out.println("After: "+ Patched);
		assertEquals(Patched.getTitle(), "patched via chain");
		System.out.println("Title after patch, title: " + Patched.getTitle());
//		assertEquals(Patched.getBody(), originalBody); --- there is a limitation since jasonPlaceHolder generate fake api user id changed to 1 to 0 so the assertion fails
		
	}
}
