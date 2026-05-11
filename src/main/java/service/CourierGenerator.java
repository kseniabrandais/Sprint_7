package service;

import model.Courier;
import utils.RandomGenerator;

public class CourierGenerator {

    public static Courier randomCourier() {
        return new Courier().withLogin(RandomGenerator.randomString(7)).withPassword(RandomGenerator.randomString(5)).withFirstName(RandomGenerator.randomString(6));
    }
}
