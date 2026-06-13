package tests;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class checkBaseTest extends baseTest{
@Test
public void sampleTest(){
	
	given().spec(requestSpec).when().get("/api/users/1").then().spec(responseSpec);
	System.out.println("Base test is working");
}
}
