package clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.UserPayload;

public class UserClient {

    public Response  createUser(UserPayload payload) {

        return RestAssured.given()
//                .header("Authorization", "Bearer " + TokenManager.getToken())
                .contentType("application/json")
                .body(payload)
                .post("/users");
    }

    public Response getUser(int id) {
        return RestAssured.get("/users/" + id);
    }
}

