package tests;

import config.TestRunner;
import io.restassured.response.Response;
import model.user.CreateOrderRequest;
import model.user.CreateOrderResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import request.RequestBuilder;

import static org.testng.Assert.*;

public class PostOrderTest extends TestRunner {

    @Test(testName = "Validate order creation for a pet")
    public void createOrderTest() {
        CreateOrderRequest createOrderRequest = CreateOrderRequest.builder()
                .id(1)
                .petId(1)
                .quantity(1)
                .build();

        Response response = RequestBuilder.postRequest(getBaseUrl(), "/store/order", createOrderRequest, getApiKey());
        Assert.assertEquals(response.getStatusCode(), 200, "The status code doesn't match.");

        CreateOrderResponse createOrderResponse = response.as(CreateOrderResponse.class);

        assertEquals(createOrderResponse.getId(), createOrderRequest.getId(), "Order ID should match request ID");
        assertEquals(createOrderResponse.getPetId(), createOrderRequest.getPetId(), "PetId should match");
        assertEquals(createOrderResponse.getQuantity(), createOrderRequest.getQuantity(), "Quantity should match");
    }
}
