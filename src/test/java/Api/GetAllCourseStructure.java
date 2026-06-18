package Api;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetAllCourseStructure {

	@Test
	public void courseStructure() {
		Map<String, Object> payload = new HashMap<>();
		payload.put("email", "sam@gmail.com");
		payload.put("password", "123");
		Response response = RestAssured
				.given()
				.contentType(ContentType.JSON)
				.body(payload)
				.when()
				.post("https://lms-server-3-wedg.onrender.com/user/login");
		String token = response.jsonPath().getString("token");
		Response res = RestAssured
				.given()
		        .header("Authorization", "Bearer " + token)
		        .when()
		        .get("https://lms-server-3-wedg.onrender.com/courses-structure/getAll");
	    res.prettyPrint();
	    res.then()
	    .statusCode(200);
	}
}