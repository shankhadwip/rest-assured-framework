package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class OAuth {

    private static final String CLIENT_SECRET = "pYTcrMwqQYEmEdkIPmUf7p2FeYutZ8yP_gIo8DiPRx2oznjlw8BCdQ6Bfu9tmwCy";
    private static final String CLIENT_ID = "0oa12u76a98VPKJ0Q698";
    private static final String TOKEN_URL = "https://trial-7723260.okta.com/oauth2/default/v1/token";

    private static String accessToken;

    @BeforeClass
    public static void fetchToken() {
        accessToken = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", CLIENT_ID)
                .formParam("client_secret", CLIENT_SECRET)
                .formParam("scope", "api-test")
            .when()
                .post(TOKEN_URL)
            .then()
                .log().all()
                .statusCode(200)
                .body("token_type", equalTo("Bearer"))
                .extract().path("access_token");
    }

    @Test
    public void printToken() {
        System.out.println("Access Token: " + accessToken);
    }
}