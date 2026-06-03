package endpoints;

import constants.Routes;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CityAPI {

    public static Response getCities() {
        return given()
                .when()
                .get(Routes.CITIES)
                .then()
                .extract().response();
    }

    public static Response searchCity(String query) {
        return given()
                .queryParam("q", query)
                .when()
                .get(Routes.CITIES)
                .then()
                .extract().response();
    }
}