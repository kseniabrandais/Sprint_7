package service;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;
import model.OrderTrack;

import static io.restassured.RestAssured.given;

public class OrderClient {
    private static final String ORDER_ENDPOINT = "/api/v1/orders";
    private static final String CANCEL_ORDER_ENDPOINT = "/api/v1/orders/cancel";

    @Step("Send POST request to make an order")
    public Response makeOrder(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(ORDER_ENDPOINT);
    }

    @Step("Send PUT request to cancel an order")
    public Response cancelOrder(OrderTrack orderTrack) {
        return given()
                .header("Content-type", "application/json")
                .body(orderTrack)
                .when()
                .put(CANCEL_ORDER_ENDPOINT);
    }
}
