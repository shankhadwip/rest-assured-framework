package tests;

import static org.testng.Assert.assertEquals;

import java.util.Map;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import models.Post;
import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

public class week2Exercise {

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
		
	}
	@Test
	public void putExercise() {
		Post beforeputPost = new Post();
		beforeputPost.setTitle("updated by Shankha Dwip");
		beforeputPost.setBody("week 2 exercise");
		
		Post updatedPost = given().
				contentType(ContentType.JSON)
				.pathParam("id", 5)
				.body(beforeputPost)
				.when()
				.put("/posts/{id}")
				.then()
				.statusCode(200)
				.extract()
				.as(Post.class);
		assertEquals(updatedPost.getTitle(), "updated by Shankha Dwip");
		assertEquals(updatedPost.getBody(), "week 2 exercise");
		System.out.println("Updated post: " + updatedPost);
		
	}
	@Test
	public void patchExercise() {
		Post existing = given().pathParam("id", 3).when().get("/posts/{id}").then().statusCode(200).extract().as(Post.class);
		
		Map<String, Object> patch = new HashMap<>();
		patch.put("title", "patched title week 2");
		Post afterPatch = given().contentType(ContentType.JSON)
				.pathParam("id", 3)
				.body(patch)
				.when()
				.patch("/posts/{id}")
				.then()
				.statusCode(200)
				.extract().as(Post.class);
		System.out.println(afterPatch);
		assertEquals(afterPatch.getTitle(), "patched title week 2");
		assertEquals(afterPatch.getId(), 3);
		assertEquals(existing.getUserId(), afterPatch.getUserId());
		
	}
	@Test 
	public void allThreeExc() {
		//Getting og title
		Post getResponse = given().pathParam("id",10)
				.when().get("/posts/{id}")
				.then()
				.statusCode(200)
				.extract()
				.as(Post.class);
		System.out.println("get response: "+  getResponse);
		System.out.println("title: "+ getResponse.getTitle());
		
		// put new body and title
		Post putPost = new Post();
		putPost.setTitle("full update");
		putPost.setBody("full exercise");
		
		Post afterPost = given().
				contentType(ContentType.JSON)
				.pathParam("id", 10)
				.body(putPost)
				.when()
				.put("/posts/{id}")
				.then()
				.statusCode(200)
				.extract()
				.as(Post.class);
		System.out.println("Updated post: " + afterPost);
		//patch new title
		Map<String, Object> patch = new HashMap<>();
		patch.put("title", "patched title week 2");
		Post afterPatch = given().contentType(ContentType.JSON)
				.pathParam("id", 10)
				.body(patch)
				.when()
				.patch("/posts/{id}")
				.then()
				.statusCode(200)
				.extract().as(Post.class);
		System.out.println(afterPatch);
		
		//delete post
		String response = given().pathParam("id", 10).when().delete("/posts/{id}").then()
				.statusCode(200).extract().asString();
		System.out.println("after delete: " + response);
	}
}
