// package utils;

// import models.request.*;

// import java.util.UUID;

// public class TestDataBuilder {

//     public static String randomEmail() {
//         return "user_" + UUID.randomUUID() + "@test.com";
//     }

//     public static RegisterRequest   getRegisterData(String email, String password) {
//         return new RegisterRequest(email, password, password);
//     }

//     public static LoginRequest getLoginData(String email, String password) {
//         return new LoginRequest(email, password);
//     }

//     public static ReservationRequest getReservationData(String userId, String adventureId) {
//         return new ReservationRequest(
//                 userId,
//                 "Raj",
//                 "2026-05-10",
//                 "2",
//                 adventureId
//         );
//     }
// }

package utils;

import endpoints.AdventureAPI;
import io.restassured.response.Response;
import models.request.LoginRequest;
import models.request.RegisterRequest;
import models.request.ReservationRequest;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class TestDataBuilder {

    private static final String DEFAULT_PASSWORD = "Password123";

    // 🔹 Generate random email
    public static String randomEmail() {
        return "user_" + UUID.randomUUID().toString().replace("-", "") + "@test.com";
    }

    // 🔹 Register Request
    public static RegisterRequest getRegisterData(String email, String password) {
        return new RegisterRequest(email, password, password);
    }

    // 🔹 Overloaded (default password)
    public static RegisterRequest getRegisterData(String email) {
        return new RegisterRequest(email, DEFAULT_PASSWORD, DEFAULT_PASSWORD);
    }

    // 🔹 Login Request
    public static LoginRequest getLoginData(String email, String password) {
        return new LoginRequest(email, password);
    }

    // 🔹 Reservation Request
    public static ReservationRequest getReservationData(String userId, String adventureId) {
        return new ReservationRequest(
                userId,
                "testuser",              // can be parameterized later
                getFutureDate(),    // dynamic date
                "2",
                adventureId
        );
    }

    // 🔹 Generate future date (important: past date will fail API)
    public static String getFutureDate() {
        return LocalDate.now()
                .plusDays(1)
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    // 🔹 Fetch random adventureId dynamically
    public static String getRandomAdventureId() {

        Response res = AdventureAPI.getAdventuresByCity("bengaluru");

        res.then().statusCode(200);

        List<Map<String, Object>> list = res.jsonPath().getList("");

        if (list == null || list.isEmpty()) {
            throw new RuntimeException("No adventures found for city");
        }

        int index = new Random().nextInt(list.size());

        return list.get(index).get("id").toString();
    }
}