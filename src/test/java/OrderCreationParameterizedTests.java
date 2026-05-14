import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.Order;
import model.OrderTrack;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import service.OrderClient;
import service.OrderGenerator;
import utils.BaseTest;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.hamcrest.CoreMatchers.notNullValue;


@RunWith(Parameterized.class)
public class OrderCreationParameterizedTests extends BaseTest {

    private List<String> color;
    private OrderTrack trackID;

    public OrderCreationParameterizedTests(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getColor() {
        return Arrays.asList(new Object[][]{
                {Arrays.asList("")},
                {null},
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")}
        });
    }

    @Test
    @DisplayName("Successful order creation with response code 201 and order track in the response body")
    public void successfulOrderWithTrackIdParametrizedTest() {
        Order order = OrderGenerator.defaultOrder();
        order.setColor(color);
        OrderClient orderClient = new OrderClient();
        Response response = orderClient.makeOrder(order);
        trackID = response.as(OrderTrack.class);
        Assert.assertEquals(201, response.getStatusCode());
        response.then()
                .body("track", notNullValue());
    }

    @After
    public void cancelCreatedOrderAfterTest() {
        OrderClient orderClient = new OrderClient();
        orderClient.cancelOrder(trackID);
    }

}
