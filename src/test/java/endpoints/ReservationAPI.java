package endpoints;

import constants.Routes;
import io.restassured.response.Response;
import models.request.DeleteReservationRequest;
import models.request.ReservationRequest;

import static io.restassured.RestAssured.given;

import javax.print.DocFlavor.STRING;

public class ReservationAPI {

    public static Response createReservation(String token, ReservationRequest body) {
        return given()
                .log().all()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(Routes.CREATE_RESERVATION)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response getReservations(String token, String userId) {
        return given()
                .header("Authorization", "Bearer " + token)
                .queryParam("id", userId) 
                .when()
                .get(Routes.GET_RESERVATIONS)
                .then()
                .extract().response();
    }

    public static Response deleteReservation(String token, String reservationId, String userId) {
        return given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .pathParam("id", reservationId) 
                .body("{ \"userId\": \"" + userId + "\" }") 
                .when()
                .delete(Routes.DELETE_RESERVATION)
                .then()
                .log().all()
                .extract().response();
    }

}