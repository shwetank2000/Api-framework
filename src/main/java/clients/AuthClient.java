package clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.ConfigManager;

public class AuthClient {

    public static String getAccessToken() {

        RestAssured.baseURI = ConfigManager.get("base.url");
        Response response =
                RestAssured.given()
                        .formParam("grant_type", "client_credentials")
                        .formParam("client_id", "dummy")
                        .formParam("client_secret", "dummy")
                        .post("/token");

        return response.jsonPath().getString("access_token");
    }
}

