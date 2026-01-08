package tests;

import base.BaseTest;
import clients.UserClient;
import io.restassured.response.Response;
import pojo.UserPayload;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserApiTest extends BaseTest {
    int userId;

    UserClient client = new UserClient();

    @Test()
    public void createUserTest() {

        UserPayload payload = new UserPayload("John", "john@test.com");

        Response response= client.createUser(payload);

        response
                .then()
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath("schema/user-schema.json"));

        userId= response.jsonPath().getInt("id");
        System.out.println("Id is "+ userId);

    }
}

