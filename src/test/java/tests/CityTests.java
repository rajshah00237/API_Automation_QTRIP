package tests;

import base.BaseTest;
import endpoints.CityAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class CityTests extends BaseTest {

    // TC07
    @Test(priority = 1)
    public void testGetAllCities() {
        Response res = CityAPI.getCities();

        res.then().statusCode(200);

        List<Map<String, Object>> cities = res.jsonPath().getList("");

        Assert.assertFalse(cities.isEmpty());
    }

    // TC08
    @Test(priority = 2)
    public void testSearchValidCity() {
        Response res = CityAPI.searchCity("beng");

        res.then().statusCode(200);

        List<Map<String, Object>> cities = res.jsonPath().getList("");

        Assert.assertFalse(cities.isEmpty());
    }

    // TC09
    @Test(priority = 3)
    public void testSearchShortQuery() {
        Response res = CityAPI.searchCity("be");

        res.then().statusCode(404);
    }
}