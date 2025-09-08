package tests;

import config.TestRunner;
import io.restassured.response.Response;
import model.user.GetPetResponse;
import org.testng.annotations.Test;
import request.RequestBuilder;

import static org.testng.Assert.assertEquals;

public class GetPetByIdTest extends TestRunner {

    @Test(testName = "Validate getting a pet by its id.")
    public void petFoundTest() {
        Response response = RequestBuilder.getRequest(getBaseUrl(), "/pet/1", getApiKey());
        GetPetResponse getPetResponse = response.as(GetPetResponse.class);

        assertEquals(response.getStatusCode(), 200, "The status code doesn't match.");
        assertEquals(getPetResponse.getId(), 1, "The id should match.");
        assertEquals(getPetResponse.getName(), "doggie", "The name should match.");
        assertEquals(getPetResponse.getStatus(), "available", "The status should match.");
    }
}
