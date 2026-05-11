import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import service.OrderListClient;

import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderListTests {

    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    @DisplayName("Successfully retrieved order list with response code 200")
    public void status200WhenGettingOrderListTest() {
        OrderListClient orderListClient = new OrderListClient();
        Response response = orderListClient.getOrders();
        Assert.assertEquals(200, response.getStatusCode());
    }

    @Test
    @DisplayName("Successfully retrieved list of orders in the response body")
    public void gettingOrderListInBodyTest() {
        OrderListClient orderListClient = new OrderListClient();
        Response response = orderListClient.getOrders();
        response.then()
                .body("orders", notNullValue());
    }

}
