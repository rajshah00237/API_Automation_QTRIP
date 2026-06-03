package endpoints;

import constants.Routes;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AdventureAPI {

    public static Response getAdventuresByCity(String city) {
        return given()
                .queryParam("city", city)
                .when()
                .get(Routes.ADVENTURES)
                .then()
                .extract().response();
    }

    public static Response getAdventureDetail(String id) {
        return given()
                .queryParam("adventure", id)
                .when()
                .get(Routes.ADVENTURE_DETAIL)
                .then()
                .extract().response();
    }
}