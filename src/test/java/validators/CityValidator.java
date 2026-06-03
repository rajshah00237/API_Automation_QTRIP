// package validators;

// import org.testng.Assert;
// import java.util.*;

// public class CityValidator {

//     public static void validateCityList(List<Map<String, Object>> cities) {

//         Assert.assertNotNull(cities);
//         Assert.assertFalse(cities.isEmpty());

//         for (Map<String, Object> city : cities) {
//             Assert.assertNotNull(city.get("id"));
//             Assert.assertNotNull(city.get("city"));
//             Assert.assertNotNull(city.get("description"));
//         }
//     }
// }