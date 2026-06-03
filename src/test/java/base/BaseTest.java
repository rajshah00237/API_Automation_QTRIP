package base;

import constants.Routes;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void setup() {
        RestAssured.baseURI = Routes.BASE_URL;
        System.out.println("Base URI set to: " + RestAssured.baseURI);
    }
}