package tests;

import config.TestRunner;
import io.restassured.response.Response;
import model.user.CreateUserRequest;
import model.user.CreateUserResponse;
import org.testng.annotations.Test;
import request.RequestBuilder;

import static org.testng.Assert.*;

public class PostUserTests extends TestRunner {

    @Test(testName = "Validate user creation")
    public void createUserTest() {
        CreateUserRequest createUserRequest = CreateUserRequest.builder()
                .Id(95)
                .firstName("Juanes")
                .lastName("Trillos")
                .username("JuanesTmz")
                .password("maracuya123")
                .build();

        Response r = RequestBuilder.postRequest(getBaseUrl(), "/user", createUserRequest, getApiKey());
        assertEquals(r.getStatusCode(), 200, "The status code doesn't match.");

        CreateUserResponse resp = r.as(CreateUserResponse.class);
        assertEquals(Integer.valueOf(200), resp.getCode());
        assertEquals("95", resp.getMessage());
        long createdId = Long.parseLong(resp.getMessage());
    }
}
