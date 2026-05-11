package service;

import model.Order;

public class OrderGenerator {

    public static Order defaultOrder() {
        return new Order()
                .withFirstName("Олег")
                .withLastName("Олегов")
                .withAddress("Улица Лосиная д. 1")
                .withMetroStation("Таганская")
                .withPhone("+79166860012")
                .withRentTime(2)
                .withDeliveryDate("2026-06-06")
                .withComment("Привезите чистеньким");
    }
}
