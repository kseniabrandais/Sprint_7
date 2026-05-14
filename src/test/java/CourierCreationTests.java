import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.Courier;
import model.CourierId;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;
import service.CourierClient;
import service.CourierGenerator;
import utils.BaseTest;
import utils.RandomGenerator;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;

public class CourierCreationTests extends BaseTest {

    private CourierId createdCourierId;

    @Test
    @DisplayName("Successful creation of a courier with response code 201 and ok: true in the response body")
    public void createCourierTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(201, response.getStatusCode());
        response.then()
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Status 409 and error message \"This login is already in use\" when creating a courier with an existing login")
    public void status409WithLoginInUseMessageWhenCreatingCourierWithExistingLoginTest() {
        Courier courier = CourierGenerator.randomCourier();
        CourierClient courierClient = new CourierClient();
        courierClient.create(courier);
        String existingCourierLogin = courier.getLogin();
        Courier secondCourier = new Courier().withLogin(existingCourierLogin).withPassword(RandomGenerator.randomString(7));
        Response response = courierClient.create(secondCourier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(409, response.getStatusCode());
        response.then()
                .body("message", containsString("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Status 400 when creating a courier with an empty login")
    public void status400WhenCreatingCourierWithEmptyLoginTest() {
        Courier courier = new Courier().withLogin("").withPassword(RandomGenerator.randomString(7));
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(400, response.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 and error message \"Insufficient data to create an account\" when creating a courier without a login (null)")
    public void status400WithNotEnoughDataMessageWhenCreatingCourierWithNullLoginTest() {
        Courier courier = new Courier().withLogin(null).withPassword(RandomGenerator.randomString(7));
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(400, response.getStatusCode());
        response.then()
                .body("message", containsString("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Status 400 when creating a courier with an empty password")
    public void status400WhenCreatingCourierWithEmptyPasswordTest() {
        Courier courier = new Courier().withLogin(RandomGenerator.randomString(7)).withPassword("");
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(400, response.getStatusCode());
    }

    @Test
    @DisplayName("Status 400 and error message \"Not enough data to create an account\" when creating a courier without a password (null)")
    public void status400WithNotEnoughDataMessageWhenCreatingCourierWithNullPasswordTest() {
        Courier courier = new Courier().withLogin(RandomGenerator.randomString(7)).withPassword(null);
        CourierClient courierClient = new CourierClient();
        Response response = courierClient.create(courier);
        createdCourierId = response.as(CourierId.class);
        Assert.assertEquals(400, response.getStatusCode());
        response.then()
                .body("message", containsString("Недостаточно данных для создания учетной записи"));
    }

    @After
    public void deleteCreatedCourierAfterTest() {
        CourierClient courierClient = new CourierClient();
        courierClient.delete(createdCourierId);
    }
}