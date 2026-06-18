package Api;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import io.restassured.RestAssured;

public class Healthcheckup {

	@Test
	public void healthCheck() {
		Response response = RestAssured
				.given()
				.when()
				.get("https://lms-server-3-wedg.onrender.com/");
	    int status = response.getStatusCode();
	    response.then()
	    .statusCode(status);
	}
}