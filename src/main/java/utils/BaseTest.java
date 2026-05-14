package utils;

import io.restassured.RestAssured;
import org.junit.Before;

public abstract class BaseTest {
    protected static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }
}