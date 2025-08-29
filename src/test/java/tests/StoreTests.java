package tests;

import base.BaseTest;
import endpoints.StoreEndpoints;
import models.Order;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class StoreTests extends BaseTest {

    Order orderPayload;
    long createdOrderId;

    @BeforeClass
    public void setupData() {
        Faker faker = new Faker();
        orderPayload = new Order();
        orderPayload.setId(faker.number().randomNumber());
        orderPayload.setPetId(faker.number().randomNumber());
        orderPayload.setQuantity(1);
        orderPayload.setShipDate("2025-08-28T00:00:00.000Z");
        orderPayload.setStatus("placed");
        orderPayload.setComplete(true);
    }

    @Test(priority = 1)
    public void testPlaceOrder() {
        Response res = StoreEndpoints.placeOrder(orderPayload);
        res.then().statusCode(200);
        createdOrderId = res.jsonPath().getLong("id");
    }

    @Test(priority = 2)
    public void testGetOrder() {
        Response res = StoreEndpoints.getOrderById(createdOrderId);
        res.then().statusCode(200)
           .body("id", equalTo((int) createdOrderId));
    }

    @Test(priority = 3)
    public void testGetInventory() {
        Response res = StoreEndpoints.getInventory();
        res.then().statusCode(200);
    }

    @Test(priority = 4)
    public void testDeleteOrder() {
        Response res = StoreEndpoints.deleteOrder(createdOrderId);
        res.then().statusCode(200);
    }
}
