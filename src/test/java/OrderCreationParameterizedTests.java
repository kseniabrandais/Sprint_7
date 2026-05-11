import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.Order;
import model.OrderTrack;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import service.OrderClient;
import service.OrderGenerator;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.hamcrest.CoreMatchers.notNullValue;


@RunWith(Parameterized.class)
public class OrderCreationParameterizedTests {

    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";
    private List<String> color;
    private OrderTrack trackID;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    public OrderCreationParameterizedTests(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getColor() {
        return Arrays.asList(new Object[][] {
                {Arrays.asList("")},
                {null},
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")}
        });
    }

    @Test
    @DisplayName("Successful order creation with response code 201")
    public void successfulOrderParametrizedTest() {
        Order order = OrderGenerator.defaultOrder();
        order.setColor(color);
        OrderClient orderClient = new OrderClient();
        Response response = orderClient.makeOrder(order);
        trackID = response.as(OrderTrack.class);
        Assert.assertEquals(201, response.getStatusCode());
    }

    @Test //
    @DisplayName("Successfully created order with track in the response body")
    public void orderTrackInBodyAfterSuccessfulOrderParametrizedTest() {
        Order order = OrderGenerator.defaultOrder();
        order.setColor(color);
        OrderClient orderClient = new OrderClient();
        Response response = orderClient.makeOrder(order);
        trackID = response.as(OrderTrack.class);
        response.then()
                .body("track", notNullValue());
    }

    @After
    public void cancelCreatedOrderAfterTest() {
        OrderClient orderClient = new OrderClient();
        orderClient.cancelOrder(trackID);
    }

}
