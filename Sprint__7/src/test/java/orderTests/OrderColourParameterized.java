package orderTests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import orderData.OrderFild;
import orderData.OrderTestsMethods;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderColourParameterized {

    private final List<String> colour;
    private int track;
    private OrderTestsMethods orderTestsMethods;

    public OrderColourParameterized(List<String> colour) {
        this.colour = colour;
    }

    @Parameterized.Parameters(name = "Цвет самоката: {0}")
    public static Object[][] getScooterColour() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GRAY")},
                {List.of("BLACK", "GRAY")},
                {List.of()}
        };
    }

    @Before
    public void setUp() {
        orderTestsMethods = new OrderTestsMethods();
    }

    @After
    @Step("Отмена тестового заказа")
    public void cancelTestOrder() {
        if (track != 0) {
            orderTestsMethods.cancelOrder(track);
        }
    }

    @Test
    @DisplayName("Выбираем разные цвета самоката при заказе")
    @Description("Проверяем, что заказать самокат можно разных цветов")
    public void orderChoosСolorScooter() {
        OrderFild orderFild = new OrderFild(colour);
        ValidatableResponse responseCreateOrder = orderTestsMethods.createNewOrder(orderFild);
        track = responseCreateOrder.extract().path("track");
        responseCreateOrder.assertThat()
                .statusCode(201)
                .body("track", is(notNullValue()));
    }
}