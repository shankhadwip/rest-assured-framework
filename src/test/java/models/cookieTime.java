package models;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import tests.baseTest;

public class cookieTime extends baseTest {

	
	//first manual way == Postman and reqres -- one echoes and one we the token first then use it manually
	
	
	@Test
	public void manualCookieReqres() {
	    // Step 1 — login, extract cookie from Set-Cookie header
	    String sessionCookie = given()
	        .spec(requestSpec)
	    .when()
	        .post("/api/login")
	    .then()
	        .spec(responseSpec)
	        .extract()
	        .cookie("token"); // from Set-Cookie header

	    System.out.println("Extracted cookie: " + sessionCookie);

	    // Step 2 — reuse in next request
	    given()
	        .baseUri("https://reqres.in")
	        .cookie("token", sessionCookie)
	    .when()
	        .get("/api/users/2")
	    .then()
	        .statusCode(200)
	        .log().all();
	}
//	@Test
//	public void manualCookiePostman() {
//		 // step 1 — make a request that sets a cookie
//        // postman-echo /get echoes back request details
//        Response response = given().baseUri("https://postman-echo.com").cookie("myCookie","CookieValue123 ").when().get("/get").then().statusCode(200).extract().response();
//        
//        //step 2  — extract cookie from response
//        // postman-echo echoes cookies back in the body
//        
//        String cookieValue = response.jsonPath().getString("header.cookie");
//        System.out.println("Got cookie: " + cookieValue);
//
//        //let us reuse the cookie
//        
//        given()
//        .baseUri("https://postman-echo.com")
//        .header("myCookie", cookieValue)
//    .when()
//        .get("/get")
//    .then()
//        .statusCode(200);
//        
//        System.out.println("Cookie resused");
//
//	
//	}
}
