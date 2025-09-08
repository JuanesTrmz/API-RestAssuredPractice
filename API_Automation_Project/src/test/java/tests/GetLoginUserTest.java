package tests;

import config.TestRunner;
import io.restassured.response.Response;
import model.user.GetLoginResponse;
import org.testng.annotations.Test;
import request.RequestBuilder;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class GetLoginUserTest extends TestRunner {

    @Test(testName = "Validate user login")
    public void userLoginTest() {
        String username = "JuanesTmz";
        String password = "maracuya123";

        Response response = RequestBuilder.getRequest(getBaseUrl(), "/user/login?username=" + username + "&password=" + password, getApiKey());
        GetLoginResponse getLoginResponse = response.as(GetLoginResponse.class);

        assertEquals(response.getStatusCode(), 200, "The status code doesn't match.");
        assertEquals(getLoginResponse.getCode(), Integer.valueOf(200), "Code should be 200.");
        assertTrue(getLoginResponse.getMessage().contains("logged in user session"), "Message should confirm login session.");
    }
}
