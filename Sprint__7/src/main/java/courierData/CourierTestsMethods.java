package courierData;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static courierData.EndpointAndURL.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CourierTestsMethods {

    @Step("Регистрация нового курьера")

    public ValidatableResponse createCourier(CourierFild courierModel) {
        return requestSpec()
                .body(courierModel)
                .when()
                .post(COURIER_POST_CREATE)
                .then()
                .log().all();
    }

    @Step("Авторизация курьера")
    public ValidatableResponse loginCourier(CourierLogin courierLogin) {
        return requestSpec()
                .body(courierLogin)
                .when()
                .post(COURIER_POST_LOGIN)
                .then()
                .log().all();
    }

    @Step("Регистрация курьера с правильными данными")
    public void createCourierSuccess(ValidatableResponse response) {
        response.assertThat()
                .statusCode(201)
                .body("ok", is(true));
    }

    @Step("Получаем ошибку, если вводим неполные данные")
    public void createCourierError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Получаем ошибку, если пытаемся использовать уже зарегистрированный логин")
    public void createCourierLoginError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Получаем ID при логине с правильными данными")
    public int loginCourierOk(ValidatableResponse response) {
        return response.assertThat()
                .statusCode(200)
                .body("id", greaterThan(0))
                .extract()
                .path("id");
    }

    @Step("Получаем ошибку, если вводим неполные данные")
    public void loginCourierError(ValidatableResponse response) {
        response.assertThat()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Получаем ошибку, если данные невалидеы")
    public void loginCourierErrorAccountNotFound(ValidatableResponse response) {
        response.assertThat()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }


    public static RequestSpecification requestSpec() {
        return given().log().all()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL);
    }



    @Step("Удаление курьера")
    public ValidatableResponse deleteCourier(int courierId) {
        return requestSpec()
                .when()
                .delete(COURIER_DELETE + courierId)
                .then()
                .log().all();
    }



}