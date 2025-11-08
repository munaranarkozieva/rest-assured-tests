package api;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BonusCrudTests {

  private static final String BASE_URL = "https://jsonplaceholder.typicode.com/users";

  @Test
  public void testCreateUser() {
    String requestBody = """
            {
              "name": "John Doe",
              "username": "johndoe",
              "email": "john.doe@example.com"
            }
        """;

    given()
        .header("Content-Type", "application/json")
        .body(requestBody)
        .when()
        .post(BASE_URL)
        .then()
        .statusCode(201)
        .body("name", equalTo("John Doe"));
  }

  @Test
  public void testUpdateUser() {
    String requestBody = """
            {
              "name": "John Updated",
              "username": "johnny",
              "email": "johnny@example.com"
            }
        """;

    given()
        .header("Content-Type", "application/json")
        .body(requestBody)
        .when()
        .put(BASE_URL + "/1")
        .then()
        .statusCode(200)
        .body("name", equalTo("John Updated"));
  }

  @Test
  public void testDeleteUser() {
    given()
        .when()
        .delete(BASE_URL + "/1")
        .then()
        .statusCode(200);
  }
}
