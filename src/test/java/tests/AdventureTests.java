package tests;

import base.BaseTest;
import endpoints.AdventureAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class AdventureTests extends BaseTest {

    // TC10
    @Test
    public void testGetAdventuresByCity() {
        Response res = AdventureAPI.getAdventuresByCity("bengaluru");

        res.then().statusCode(200);

        List<Map<String, Object>> list = res.jsonPath().getList("");

        Assert.assertFalse(list.isEmpty(), "Adventure list should not be empty");
    }

    // TC11
    @Test
    public void testInvalidCity() {
        Response res = AdventureAPI.getAdventuresByCity("xyz");

        res.then().statusCode(400);
    }

    // TC12 (FIXED)
    @Test
    public void testGetAdventureDetail() {

        // Step 1: Fetch adventures to get a valid ID
        Response listRes = AdventureAPI.getAdventuresByCity("bengaluru");
        listRes.then().statusCode(200);

        List<Map<String, Object>> list = listRes.jsonPath().getList("");
        Assert.assertFalse(list.isEmpty(), "Adventure list is empty");

        String adventureId = list.get(0).get("id").toString();

        // Step 2: Call detail API
        Response res = AdventureAPI.getAdventureDetail(adventureId);

        // Step 3: Validate
        res.then().statusCode(200);

        Assert.assertNotNull(res.jsonPath().getString("name"), "Adventure name should not be null");
    }
}