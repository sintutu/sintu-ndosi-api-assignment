package clients;

import static io.restassured.RestAssured.given;

import domain.Constants;
import domain.config.Secrets;
import domain.objects.LoginRequest;
import io.restassured.response.Response;

public class AdminClient {
  private String adminToken;

  public AdminClient() {
    setAdminToken();
  }

  public Response approveUserRegistration(String userId) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .header("Authorization", "Bearer " + adminToken)
            .log()
            .all()
            .when()
            .put(String.format("/admin/users/%s/approve", userId));
    return response;
  }

  public Response promoteUser(String userId, String role) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .header("Authorization", "Bearer " + adminToken)
            .body("{\"role\": \"" + role + "\"}")
            .log()
            .all()
            .when()
            .put(String.format("/admin/users/%s/role", userId));
    return response;
  }

  private void setAdminToken() {
    if (adminToken == null) {
      Response response =
          given()
              .baseUri(Constants.baseUri)
              .body(
                  new LoginRequest()
                      .withEmail(Secrets.getAdminEmail())
                      .withPassword(Secrets.getAdminPassword()))
              .log()
              .all()
              .post("/login");
      if (response.statusCode() != 200) {
        throw new RuntimeException("Failed to authenticate as admin: " + response.getStatusLine());
      }
      adminToken = response.jsonPath().getString("data.token");
    }
  }

  public Response deleteUser(String userId) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .header("Authorization", "Bearer " + adminToken)
            .log()
            .all()
            .when()
            .delete("/admin/users/" + userId);
    return response;
  }
}
