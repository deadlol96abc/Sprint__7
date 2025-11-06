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

public class LoginCourierTests {

    private final RandomCourierData randomCourierData = new RandomCourierData();

    private CourierTestsMethods courierTestsMethods;
    private int courierId;
    private CourierLogin courierLogin;
    private CourierFild courierFild;

    @Before
    @Step("Создаём данных для логина курьера")
    public void setUp() {

        courierTestsMethods = new CourierTestsMethods();
        courierFild = randomCourierData.createNewRandomCourier();
        courierTestsMethods.createCourier(courierFild);
        courierLogin = CourierLogin.from(courierFild);
    }

    @Test
    @DisplayName("Успешный логин курьера")
    @Description("Проверка на то, что курьер логинится с валидными данными")
    public void courierLoginOkValidData() {

        ValidatableResponse responseLoginCourier = courierTestsMethods.loginCourier(courierLogin);
        courierId = courierTestsMethods.loginCourierOk(responseLoginCourier);
    }

    @Test
    @DisplayName("Попытка залогонится, если поле логина пустое")
    @Description("Проверка на то, что курьер не может войти в систему с пустым полем логина")
    public void courierLoginErrorEmptyLogin() {

        CourierLogin courierLoginWithoutLogin = new CourierLogin("", courierFild.getPassword());
        ValidatableResponse responseLoginErrorMessage = courierTestsMethods.loginCourier(courierLoginWithoutLogin);
        courierTestsMethods.loginCourierError(responseLoginErrorMessage);
    }

    @Test
    @DisplayName("Попытка залогинится без пароля")
    @Description("Проверка на то, что курьер не может войти в систему с пустым полем пароля")
    public void courierLoginErrorEmptyPassword() {

        CourierLogin courierLoginWithoutPass = new CourierLogin(courierFild.getLogin(), "");
        ValidatableResponse responseLoginErrorMessage = courierTestsMethods.loginCourier(courierLoginWithoutPass);
        courierTestsMethods.loginCourierError(responseLoginErrorMessage);
    }

    @Test
    @DisplayName("Попытка залогинится без логина и пароля")
    @Description("Проверка на то, что курьер не может войти без логина и пароля")
    public void courierLoginErrorEmptyLoginAndPassword() {

        CourierLogin courierLoginWithoutLoginAndPassword = new CourierLogin("", "");
        ValidatableResponse responseLoginErrorMessage = courierTestsMethods.loginCourier(courierLoginWithoutLoginAndPassword);
        courierTestsMethods.loginCourierError(responseLoginErrorMessage);
    }

    @Test
    @DisplayName("Попытка войти, используя несуществующий логин")
    @Description("Проверка на то, что курьер не может войти в систему с ранее не зарегистрированным логином")
    public void courierLoginErrorAccountNotFound() {

        CourierFild nonExistentCourier = randomCourierData.createNewRandomCourier();
        CourierLogin courierLoginErrorAccountNotFound = new CourierLogin(
                nonExistentCourier.getLogin(),
                courierFild.getPassword()
        );
        ValidatableResponse responseLoginErrorMessage = courierTestsMethods.loginCourier(courierLoginErrorAccountNotFound);
        courierTestsMethods.loginCourierErrorAccountNotFound(responseLoginErrorMessage);
    }

    @After
    @Step("Удаление курьера")
    public void deleteCourier() {
        if (courierId != 0) {
            courierTestsMethods.deleteCourier(courierId);
        }
    }
}