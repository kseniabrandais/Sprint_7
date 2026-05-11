import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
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
import utils.RandomGenerator;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.notNullValue;

public class CourierLoginTests {

    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";
    private CourierId createdCourierId;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    @DisplayName("Successful courier login with response code 200")
    public void successfulLoginCourierTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(200, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Successful courier login with courier ID in the response body")
    public void loginCourierAndGetIdInBodyResponseTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        Response loginResponse = courierClient.login(courierData);
        loginResponse.then()
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Status 400 when logging in with an empty login")
    public void status400WhenLoginCourierWithEmptyLoginTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("");
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 when requesting login without a username login (null)")
    public void status400WhenLoginCourierWithNullLoginTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin(null);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 when logging in with a blank password")
    public void status400WhenLoginCourierWithEmptyPasswordTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setPassword("");
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 when requesting login without a password (null)")
    public void status400WhenLoginCourierWithNullPasswordTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setPassword(null);
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(400, loginResponse.getStatusCode());
    }

    @Test //
    @DisplayName("\"Insufficient login information\" error message when logging in with an empty username")
    public void errorMessageNotEnoughDataToLoginWhenLoginCourierWithEmptyLoginTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("");
        Response loginResponse = courierClient.login(courierData);
        loginResponse.then()
                .body("message", containsString("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("\"Insufficient login information\" error message when logging in with a blank password")
    public void errorMessageNotEnoughDataToLoginWhenLoginCourierWithEmptyPasswordTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setPassword("");
        Response loginResponse = courierClient.login(courierData);
        loginResponse.then()
                .body("message", containsString("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Status 404 when logging in with a non-existent login-password pair")
    public void status404ForUnknownUserTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("non_existing_login" + RandomGenerator.randomString(15));
        Response loginResponse = courierClient.login(courierData);
        Assert.assertEquals(404, loginResponse.getStatusCode());
    }

    @Test
    @DisplayName("\"Account not found\" error message when logging in with a non-existent login/password pair")
    public void errorMessageForUnknownUserTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        CourierData courierData = CourierData.getCourierData(courier);
        courierData.setLogin("non_existing_login" + RandomGenerator.randomString(15));
        Response loginResponse = courierClient.login(courierData);
        loginResponse.then()
                .body("message", containsString("Учетная запись не найдена"));
    }

    @After
    public void deleteCreatedCourierAfterTest() {
        CourierClient courierClient = new CourierClient();
        courierClient.delete(createdCourierId);
    }
}
