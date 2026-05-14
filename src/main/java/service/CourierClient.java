package service;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Courier;
import model.CourierData;
import model.CourierId;

import static io.restassured.RestAssured.given;

public class CourierClient {
    private static final String CREATE_ENDPOINT = "/api/v1/courier";
    private static final String LOGIN_ENDPOINT = "/api/v1/courier/login";
    private static final String DELETE_ENDPOINT = "/api/v1/courier/:id";

    @Step("Send POST request to create a courier")
    public Response create(Courier courier) {
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post(CREATE_ENDPOINT);
    }

    @Step("Send POST request to login a courier")
    public Response login(CourierData courierData) {
        return given()
                .header("Content-type", "application/json")
                .body(courierData)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    @Step("Send DELETE request to delete a courier")
    public Response delete(CourierId courierId) {
        return given()
                .header("Content-type", "application/json")
                .body(courierId)
                .when()
                .delete(DELETE_ENDPOINT);
    }
}
