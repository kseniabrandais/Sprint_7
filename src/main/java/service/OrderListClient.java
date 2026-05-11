package service;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderListClient {
    private static final String ORDER_LIST_ENDPOINT = "/api/v1/orders";

    @Step("Send GET request to receive an order list")
    public Response getOrders() {
        return given()
                .header("Content-type", "application/json")
                .when()
                .get(ORDER_LIST_ENDPOINT);
    }
}
