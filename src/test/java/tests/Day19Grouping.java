package tests;

import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Day19Grouping extends baseTest{

	
	@BeforeGroups("Smoke")
	public void smokeSetup(){
		System.out.println("Smoke tests setup is done");
	}
	
	@Test(groups = "Smoke", description = "verify api is up")  // Similarly we can create @Test(groups = "Regression)
	public void apiHealthCheck() {
		given().spec(requestSpec).when().get("/api/users/1").then().statusCode(200);
		System.out.println("Api is up");
	}
	@AfterGroups("Smoke")
	public void smokeTeardown() {
		System.out.println("Smoke tests are finished");
	}
}
