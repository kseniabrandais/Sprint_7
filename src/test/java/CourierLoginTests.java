import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.Courier;
import model.CourierData;
import model.CourierId;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import service.CourierClient;
import service.CourierGenerator;
import utils.BaseTest;
import utils.RandomGenerator;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.notNullValue;

public class CourierLoginTests extends BaseTest {

    private CourierClient courierClient;
    private Courier courier;
    private CourierId createdCourierId;


    @Before
    public void courierSetUp() {
        courierClient = new CourierClient();
        courier = CourierGenerator.randomCourier();
        Response createResponse = courierClient.create(courier);
        createdCourierId = createResponse.as(CourierId.class);
    }

    @Test
    @DisplayName("Successful courier login with response code 200 and courier ID in the response body")
    public void successfulLoginCourierWithIdInBodyTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(200, loginResponse.getStatusCode());
        loginResponse.then()
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Status 400 and error message \"Not enough data\" when logging in with an empty login")
    public void status400AndNotEnoughDataMessageWhenLoginCourierWithEmptyLoginTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("");
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
        loginResponse.then()
                .body("message", containsString("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Status 400 when requesting login without a username login (null)")
    public void status400WhenLoginCourierWithNullLoginTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin(null);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 with \"Insufficient login information\" error message when logging in with a blank password")
    public void status400AndNotEnoughDataMessageWhenLoginCourierWithEmptyPasswordTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setPassword("");
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
        loginResponse.then()
                .body("message", containsString("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Status 400 when requesting login without a password (null)")
    public void status400WhenLoginCourierWithNullPasswordTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setPassword(null);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Status 404 and \"Account not found\" error message when logging in with a non-existent login-password pair")
    public void status404AndErrorMessageForUnknownUserTest() {
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("non_existing_login" + RandomGenerator.randomString(15));
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(404, loginResponse.getStatusCode());
        loginResponse.then()
                .body("message", containsString("Учетная запись не найдена"));
    }

    @After
    public void deleteCreatedCourierAfterTest() {
        CourierClient courierClient = new CourierClient();
        courierClient.delete(createdCourierId);
    }
}