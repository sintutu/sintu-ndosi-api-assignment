package clients;

import static io.restassured.RestAssured.given;

import domain.Constants;
import domain.objects.Group;
import domain.objects.LoginRequest;
import domain.objects.RegisterUserRequest;
import domain.objects.Result;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import java.util.List;
import mappers.ApiResponseMapper;
import transport.dto.ApiListResponse;
import transport.dto.GroupResponse;

public class Client {

  public Response registerUser(
      String firstName, String lastName, String email, String password, String groupName) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .body(
                new RegisterUserRequest()
                    .withFirstName(firstName)
                    .withLastName(lastName)
                    .withEmail(email)
                    .withPassword(password)
                    .withConfirmPassword(password)
                    .withGroupName(getGroupIdByName(groupName)))
            .log()
            .all()
            .when()
            .post("/register");
    return response;
  }

  public Response login(String email, String password) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .body(new LoginRequest().withEmail(email).withPassword(password))
            .log()
            .all()
            .post("/login");
    return response;
  }

  public Response getProfile(String userToken) {
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .header("Authorization", "Bearer " + userToken)
            .log()
            .all()
            .when()
            .get("/profile");
    return response;
  }

  private String getGroupIdByName(String groupName) {
    ApiListResponse<GroupResponse> apiListResponse =
        given()
            .baseUri(Constants.baseUri)
            .log()
            .all()
            .when()
            .get("/groups")
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(new TypeRef<ApiListResponse<GroupResponse>>() {});

    Result<List<Group>> result = ApiResponseMapper.toGroupResult(apiListResponse);

    if (!result.isSuccess()) {
      throw new RuntimeException("Failed to fetch groups: " + result.getMessage());
    }

    return result.getData().stream()
        .filter(g -> groupName.equalsIgnoreCase(g.getName()))
        .findFirst()
        .map(Group::getId)
        .orElseThrow(() -> new RuntimeException("Group not found: " + groupName));
  }
}
