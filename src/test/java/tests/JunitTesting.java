package tests;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.testng.annotations.*;

@Listeners(TestListener.class)
public class JunitTesting extends BaseTestJUnit {

	
	@ParameterizedTest
	@CsvSource({"1, George", "2, Janet", "3, Emma"})
	@DisplayName("Validate Students exist CsvScource")
	public void validateStudentExits(int id, String firstName) {
		given().spec(requestSpec).pathParam("id", id).when().get("/api/users/{id}").then().spec(responseSpec) .body("data.id", equalTo(id))
        .body("data.first_name", equalTo(firstName));
		System.out.println("Got user using CsvSource");

	}
	
	@ParameterizedTest
	@ValueSource(ints = {98,99,100} )
	@DisplayName("Validate Student ids dont exists -404 using ValueSource")
	public void validateStudentsNotExist(int id) {
		given().spec(requestSpec).pathParam("id", id).when().get("api/users/{id}").then().statusCode(404);
		System.out.println("Students dont exists for " + id + " .");
	}
	
	static Stream<Arguments> provideNewStudents(){
		return Stream.of(
				Arguments.of("Shankhadwip", "SDET"),
				Arguments.of("Henry", "Dev"),
				Arguments.of("Mathew", "SD")
				);
		}
	
	@ParameterizedTest
	@MethodSource("provideNewStudents")
	@DisplayName("Enroll New students using MethodSource")
	public void enrollNewStudent(String name, String job) {
		Map<String, Object> body = new HashMap<>();
		body.put("name", name);
		body.put("job", job);
		
		//String responseName = given().................extract().path("name");
		String createdId = given().spec(requestSpec).body(body).when()
							.post("/api/users").then().spec(createdSpec)
							.extract().path("id");
		
		// JUnit5:  assertEquals(expected, actual)  ← expected FIRST  for eg. if name is extracted as a path -- assertEquals( responseName, name)
	    // TestNG:  assertEquals(actual, expected)  ← actual FIRST
		
		assertNotNull(createdId);
		System.out.println("Enrolled student "+ name +" with id: " + createdId);
	}
	
	//Regular JUnit Test
	
	@Test
	@DisplayName("Not a ddt --- no parameter needed")
	public void getUsers() {
		  given().spec(requestSpec)
          .queryParam("page", 1)
      .when()
          .get("/api/users")
      .then()
          .spec(responseSpec)
          .body("page",        equalTo(1))
          .body("total",       equalTo(12))
          .body("data.size()", equalTo(6));

      System.out.println("✅ getAllUsers passed — page 1, 12 total, 6 per page");
	}
	
	
}
