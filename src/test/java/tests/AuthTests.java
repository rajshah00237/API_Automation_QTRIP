    package tests;

    import base.BaseTest;
    import endpoints.AuthAPI;
    import io.restassured.response.Response;
    import models.request.LoginRequest;
    import models.request.RegisterRequest;
    import org.testng.Assert;
    import org.testng.annotations.Test;
    import utils.TestDataBuilder;

    public class AuthTests extends BaseTest {

        static String email = TestDataBuilder.randomEmail();
        static String password = "Password123";

        // TC01
        @Test(priority = 1)
        public void testRegisterValidUser() {
            RegisterRequest req = TestDataBuilder.getRegisterData(email, password);

            Response res = AuthAPI.register(req);

            res.then().statusCode(201);
        }

        // TC02
        @Test(priority = 2)
        public void testDuplicateEmail() {

            String email = TestDataBuilder.randomEmail();
            String password = "Password123";

            RegisterRequest req = TestDataBuilder.getRegisterData(email, password);

            // Step 1: Register first time
            AuthAPI.register(req)
                    .then()
                    .statusCode(201);

            // Step 2: Register again with same email
            Response res = AuthAPI.register(req);

            // Step 3: Validate duplicate error
            res.then().statusCode(400);
        }

        // TC03
        @Test(priority = 3)
        public void testInvalidPassword() {
            RegisterRequest req = TestDataBuilder.getRegisterData(
                    TestDataBuilder.randomEmail(), "123");

            Response res = AuthAPI.register(req);

            res.then().statusCode(400);
        }

        // TC04
        @Test(priority = 4)
        public void testLoginValid() {

            String email = TestDataBuilder.randomEmail();
            String password = "Password123";

            // Step 1: Register user
            RegisterRequest registerReq = TestDataBuilder.getRegisterData(email, password);
            AuthAPI.register(registerReq)
                    .then()
                    .statusCode(201);

            // Step 2: Login
            LoginRequest loginReq = TestDataBuilder.getLoginData(email, password);
            Response res = AuthAPI.login(loginReq);

            // Step 3: Validate
            res.then().statusCode(201);

            String token = res.jsonPath().getString("data.token");
            Assert.assertNotNull(token);
        }

        // TC05
        @Test(priority = 5)
        public void testLoginWrongPassword() {

            String email = TestDataBuilder.randomEmail();
            String correctPassword = "Password123";

            // Step 1: Register user
            RegisterRequest registerReq = TestDataBuilder.getRegisterData(email, correctPassword);
            AuthAPI.register(registerReq)
                    .then()
                    .statusCode(201);

            // Step 2: Attempt login with wrong password
            LoginRequest loginReq = TestDataBuilder.getLoginData(email, "wrongpass");
            Response res = AuthAPI.login(loginReq);

            // Step 3: Validate
            res.then().statusCode(403);
        }

        // TC06
        @Test(priority = 6)
        public void testNoTokenAccess() {
            Response res = AuthAPI.getReservationsWithoutToken();

            res.then().statusCode(401);
        }
    }