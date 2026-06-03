package endpoints;

import constants.Routes;
import io.restassured.response.Response;
import models.request.LoginRequest;
import models.request.RegisterRequest;

import static io.restassured.RestAssured.given;

public class AuthAPI {

    public static Response register(RegisterRequest body) {
        return given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(Routes.REGISTER)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response login(LoginRequest body) {
        return given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(Routes.LOGIN)
                .then()
                .log().all()
                .extract().response();
    }

    // 🔥 THIS WAS MISSING
    public static Response getReservationsWithoutToken() {
        return given()
                .when()
                .get(Routes.GET_RESERVATIONS)
                .then()
                .extract().response();
    }
}