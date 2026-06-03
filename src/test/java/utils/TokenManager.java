package utils;

import endpoints.AuthAPI;
import io.restassured.response.Response;
import models.request.LoginRequest;

public class TokenManager {

    private static String token;

    public static String getToken(String email, String password) {

        if (token == null) {
            LoginRequest login = new LoginRequest(email, password);

            Response res = AuthAPI.login(login);

            token = res.jsonPath().getString("data.token");
        }

        return token;
    }
}