package orderTests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import orderData.OrderTestsMethods;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.notNullValue;


public class GettingListOfOrders {

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверяем, что список заказов успешно получен")
    public void getOrderList() {
        OrderTestsMethods orderTestsMethods = new OrderTestsMethods();
        ValidatableResponse responseOrderList = orderTestsMethods.getOrderList();
        responseOrderList.assertThat()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}   