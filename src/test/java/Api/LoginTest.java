package Api;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
public class LoginTest {
    @Test
    public void login() {
        String requestBody = """
                {
                    "email":"sam@gmail.com",
                    "password":"123"
                }
                """;
        Response response = RestAssured
                .given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://lms-server-3-wedg.onrender.com/user/login");
        response.prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 201);
        String message = response.jsonPath()
                .getString("message[0].value");
        Assert.assertEquals(message,
                "Admin logged in successfully");
        System.out.println("Login Successful");
    }
}