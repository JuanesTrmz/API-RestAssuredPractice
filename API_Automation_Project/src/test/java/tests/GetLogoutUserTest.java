package tests;

import config.TestRunner;
import io.restassured.response.Response;
import model.user.GetLoginResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import request.RequestBuilder;

public class GetLogoutUserTest extends TestRunner {

    @Test(testName = "Validate user logout")
    public void userLogoutTest() {
        Response response = RequestBuilder.getRequest(getBaseUrl(), "/user/logout", getApiKey());
        GetLoginResponse getLoginResponse = response.as(GetLoginResponse.class);

        Assert.assertEquals(response.getStatusCode(), 200, "The status code doesn't match.");
    }
}
