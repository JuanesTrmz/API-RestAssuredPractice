package tests;

import config.TestRunner;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import model.user.GetPetResponse;
import model.user.Pet;
import org.testng.annotations.Test;
import request.RequestBuilder;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

public class GetAvailablePetsTest extends TestRunner {

    @Test(testName = "Validate getting available pets.")
    public void availablePetsTest() {
        String status = "available";

        Response response = RequestBuilder.getRequest(getBaseUrl(), "/pet/findByStatus?status=" + status, getApiKey());
        // GetPetResponse getPetResponse = response.as(GetPetResponse.class);

        List<Pet> pets = response.as(new TypeRef<List<Pet>>() {});

        assertEquals(response.getStatusCode(), 200, "The status code doesn't match.");
        assertFalse(pets.isEmpty(), "The list of pets should not be empty.");
        for (Pet pet : pets) {
            assertEquals(pet.getStatus(), "available", "All pets must be available.");
        }
    }
}
