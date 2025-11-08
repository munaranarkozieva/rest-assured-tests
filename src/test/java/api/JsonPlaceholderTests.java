package api;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.junit.jupiter.api.Test;

public class JsonPlaceholderTests {

  private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

  @Test
  public void verifyStatusCode() {
    given()
        .when()
        .get(BASE_URL + "/users")
        .then()
        .statusCode(200);
  }

  @Test
  public void verifyResponseHeader() {
    given()
        .when()
        .get(BASE_URL + "/users")
        .then()
        .statusCode(200)
        .header("Content-Type", "application/json; charset=utf-8");
  }

  @Test
  public void verifyResponseBody() {
    given()
        .when()
        .get(BASE_URL + "/users")
        .then()
        .statusCode(200)
        .body("size()", equalTo(10));
  }
}
