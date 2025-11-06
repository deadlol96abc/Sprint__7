package courierData;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;

public class RandomCourierData {

    static Faker faker = new Faker();

    public static final String NEW_LOGIN_FAKED = faker.name().username();
    @Step("Создаём курьера со случайными данными")
    public CourierFild createNewRandomCourier() {
        return new CourierFild(
                faker.name().username(),
                faker.internet().password(),
                faker.name().firstName());
    }

}
