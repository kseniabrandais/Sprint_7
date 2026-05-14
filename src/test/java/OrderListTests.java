import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.Test;
import service.OrderListClient;
import utils.BaseTest;

import static org.hamcrest.CoreMatchers.notNullValue;

public class OrderListTests extends BaseTest {

    @Test
    @DisplayName("Successfully retrieved order list with response code 200 and list of orders in the response body")
    public void status200WithOrderListInBodyWhenGettingOrderListTest() {
        OrderListClient orderListClient = new OrderListClient();
        Response response = orderListClient.getOrders();
        Assert.assertEquals(200, response.getStatusCode());
        response.then()
                .body("orders", notNullValue());
    }
}