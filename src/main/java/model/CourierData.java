package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourierData {
    private String login;
    private String password;

    public static CourierData getCourierData(Courier courier) {
        return new CourierData(courier.getLogin(), courier.getPassword());
    }
}