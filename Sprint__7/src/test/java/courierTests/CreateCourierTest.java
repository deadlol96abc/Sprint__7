package courierTests;

import courierData.CourierFild;
import courierData.CourierLogin;
import courierData.CourierTestsMethods;
import courierData.RandomCourierData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CreateCourierTest {

    protected final RandomCourierData randomCourierData = new RandomCourierData();

    private CourierFild courierFild;
    private CourierTestsMethods courierTestsMethods;
    private int courierId;

    @Before
    @Step("Создание тестовых данных курьера")
    public void setUp() {
        courierTestsMethods = new CourierTestsMethods();
        courierFild = randomCourierData.createNewRandomCourier();
    }


    @Test
    @DisplayName("Создание нового курьера")
    @Description("Проверка на создание курьера")
    public void courierCanBeCreated() {

        ValidatableResponse responseCreateCourier = courierTestsMethods.createCourier(courierFild);
        CourierLogin courierLogin = CourierLogin.from(courierFild);
        courierId = courierTestsMethods.loginCourier(courierLogin).extract().path("id");
        courierTestsMethods.createCourierSuccess(responseCreateCourier);
    }

    @Test
    @DisplayName("Создаём курьера без логина")
    @Description("Проверка на то, что курьера нельзя создать без логина")
    public void courierCanNotBeCreatedWithoutLogin() {

        courierFild.setLogin(null);
        ValidatableResponse responseNullLogin = courierTestsMethods.createCourier(courierFild);
        courierTestsMethods.createCourierError(responseNullLogin);
    }

    @Test
    @DisplayName("Создаём курьера без пароля")
    @Description("Проверка на то, что курьера нельзя создать без пароля")
    public void courierCanNotBeCreatedWithoutPassword() {

        courierFild.setPassword(null);
        ValidatableResponse responseNullPassword = courierTestsMethods.createCourier(courierFild);
        courierTestsMethods.createCourierError(responseNullPassword);
    }

    @Test
    @DisplayName("Создаём курьера без логина и пароля")
    @Description("Проверка на то, что курьера нельзя создать без логина и пароля")
    public void courierCanNotBeCreatedWithoutLoginAndPassword() {

        courierFild.setLogin(null);
        courierFild.setPassword(null);
        ValidatableResponse responseNullFields = courierTestsMethods.createCourier(courierFild);
        courierTestsMethods.createCourierError(responseNullFields);
    }

    @Test
    @DisplayName("Создаём курьера, используя данные, которые уже зарегистрированы")
    @Description("Проверка на то, что курьера нельзя создать с уже зарегистрированным логином")
    public void courierCanNotBeCreatedWithSameLogin() {

        courierTestsMethods.createCourier(courierFild);
        ValidatableResponse responseCreateCourier = courierTestsMethods.createCourier(courierFild);
        courierTestsMethods.createCourierLoginError(responseCreateCourier);
    }

    @After
    @Step("Удаление тестовых данных")
    public void tearDown() {

        if (courierId != 0) {
            courierTestsMethods.deleteCourier(courierId);
        }
    }


}

