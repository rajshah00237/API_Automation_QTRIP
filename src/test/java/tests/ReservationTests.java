package tests;

import base.BaseTest;
import endpoints.AuthAPI;
import endpoints.AdventureAPI;
import endpoints.ReservationAPI;
import io.restassured.response.Response;
import models.request.LoginRequest;
import models.request.RegisterRequest;
import models.request.ReservationRequest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestDataBuilder;

import java.util.List;
import java.util.Map;

public class ReservationTests extends BaseTest {

    String email;
    String password = "Password123";
    String token;
    String userId;
    String adventureId;
    String reservationId;

    @BeforeClass
    public void setupUser() {

        email = TestDataBuilder.randomEmail();

        // Register
        RegisterRequest reg = TestDataBuilder.getRegisterData(email, password);
        AuthAPI.register(reg);

        // Login
        LoginRequest login = TestDataBuilder.getLoginData(email, password);
        Response loginRes = AuthAPI.login(login);

        token = loginRes.jsonPath().getString("data.token");
        userId = loginRes.jsonPath().getString("data.id");

        // Get adventure
        Response advRes = AdventureAPI.getAdventuresByCity("bengaluru");

        List<Map<String, Object>> adventures = (List<Map<String, Object>>) (List<?>) advRes.jsonPath().getList("",
                Map.class);
        adventureId = adventures.get(0).get("id").toString();
    }

    // TC13
    @Test(priority = 1)
    public void testCreateReservation() {

        ReservationRequest req = TestDataBuilder.getReservationData(userId, adventureId);

        Response res = ReservationAPI.createReservation(token, req);

        res.then().statusCode(200);
    }

    // TC14
    @Test(priority = 2)
    public void testMissingFields() {

        ReservationRequest req = new ReservationRequest(null, null, null, null, null);

        Response res = ReservationAPI.createReservation(token, req);

        res.then().statusCode(400);
    }

    // TC15
    @Test(priority = 3)
    public void testGetReservations() {

        String password = "Password123";
        String email = TestDataBuilder.randomEmail();

        // Step 1: Register
        AuthAPI.register(
                TestDataBuilder.getRegisterData(email, password)).then().statusCode(201);

        // Step 2: Login
        Response loginRes = AuthAPI.login(
                TestDataBuilder.getLoginData(email, password));

        loginRes.then().statusCode(201);

        String token = loginRes.jsonPath().getString("data.token");
        String userId = loginRes.jsonPath().getString("data.id");

        // Step 3: Create reservation
        String adventureId = TestDataBuilder.getRandomAdventureId();

        ReservationRequest req = TestDataBuilder.getReservationData(userId, adventureId);

        ReservationAPI.createReservation(token, req)
                .then()
                .statusCode(200);

        // Step 4: Get reservations (FIXED API)
        Response res = ReservationAPI.getReservations(token, userId);

        res.then().statusCode(200);

        List<Map<String, Object>> list = res.jsonPath().getList("");

        Assert.assertFalse(list.isEmpty(), "Reservation list should not be empty");

        String reservationId = list.get(0).get("id").toString();
        Assert.assertNotNull(reservationId);
    }

    // TC16
    @Test(priority = 4)
    public void testCancelReservation() {

        String password = "Password123";
        String email = TestDataBuilder.randomEmail();

        // Step 1: Register
        AuthAPI.register(
                TestDataBuilder.getRegisterData(email, password)).then().statusCode(201);

        // Step 2: Login
        Response loginRes = AuthAPI.login(
                TestDataBuilder.getLoginData(email, password));

        loginRes.then().statusCode(201);

        String token = loginRes.jsonPath().getString("data.token");
        String userId = loginRes.jsonPath().getString("data.id");

        // Step 3: Create reservation
        String adventureId = TestDataBuilder.getRandomAdventureId();

        ReservationRequest req = TestDataBuilder.getReservationData(userId, adventureId);

        ReservationAPI.createReservation(token, req)
                .then()
                .statusCode(200);

        // Step 4: Get reservations (IMPORTANT FIX)
        Response getRes = ReservationAPI.getReservations(token, userId);

        getRes.then().statusCode(200);

        List<Map<String, Object>> list = getRes.jsonPath().getList("");

        Assert.assertFalse(list.isEmpty(), "No reservations found");

        String reservationId = list.get(0).get("id").toString();

        // Step 5: Delete reservation
        Response deleteRes = ReservationAPI.deleteReservation(token, reservationId, userId);

        deleteRes.then().statusCode(200);
    }
}