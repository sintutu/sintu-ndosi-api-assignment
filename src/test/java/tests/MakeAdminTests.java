package tests;

import clients.AdminClient;
import clients.Client;
import domain.objects.*;
import io.restassured.common.mapper.TypeRef;
import mappers.ApiResponseMapper;
import mappers.OperationMapper;
import net.datafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import transport.dto.*;

public class MakeAdminTests {

  private Client client;
  private AdminClient adminClient;

  private Faker faker = new Faker();
  private String firstName;
  private String lastName;
  private String email;
  private String password;
  private final String groupName = "Group A";
  private String userId;
  private String userToken;

  @BeforeClass
  public void setUp() {
    client = new Client();
    adminClient = new AdminClient();
  }

  @Test
  public void registerUser() {
    // Arrange
    firstName = faker.name().firstName();
    lastName = faker.name().lastName();
    email = faker.internet().emailAddress();
    password = faker.regexify("[A-Z]{1}[a-z]{5}[0-9]{2}[@#$%]{1}");

    // Act
    ApiObjectResponse<RegisterUserResponse> response =
        client
            .registerUser(firstName, lastName, email, password, groupName)
            // Assert
            .then()
            .log()
            .all()
            .statusCode(201)
            .extract()
            .as(new TypeRef<ApiObjectResponse<RegisterUserResponse>>() {});

    Result<RegisteredUser> result = ApiResponseMapper.toRegisteredUser(response);
    userId = result.getData().getId();

    Assert.assertNotNull(userId);
  }

  @Test(dependsOnMethods = "registerUser")
  public void approveUser() {
    // Arrange
    // Act
    ApiObjectResponse<ApproveUserResponse> response =
        adminClient
            .approveUserRegistration(userId)
            // Assert
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(new TypeRef<>() {});

    Result<ApprovedUser> result = ApiResponseMapper.toApprovedUser(response);
    userId = result.getData().getId();

    Assert.assertNotNull(userId);
  }

  @Test(dependsOnMethods = "approveUser")
  public void promoteToAdmin() {
    // Arrange
    // Act
    ApiObjectResponse<UpdateUserRoleResponse> response =
        adminClient
            .promoteUser(userId, "admin")
            // Assert
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(new TypeRef<ApiObjectResponse<UpdateUserRoleResponse>>() {});
    Result<UserRoleUpdated> result = ApiResponseMapper.toUpdatedRole(response);
    userId = result.getData().getId();
  }

  @Test(dependsOnMethods = "promoteToAdmin")
  public void loginAsUser() {
    // Arrange
    // Act
    ApiObjectResponse<LoginResponse> response =
        client
            .login(email, password)
            // Assert
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(new TypeRef<ApiObjectResponse<LoginResponse>>() {});

    Result<AuthenticatedUser> result = ApiResponseMapper.toAuthenticatedUser(response);

    Assert.assertNotNull(result.getData().getToken(), "Login should return a token");
    userToken = result.getData().getToken();
  }

  @Test(dependsOnMethods = "loginAsUser")
  public void userShouldHaveAdminAccess() {
    // Arrange
    // Act
    ApiObjectResponse<ProfileResponse> response =
        client
            .getProfile(userToken)
            // Assert
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(new TypeRef<ApiObjectResponse<ProfileResponse>>() {});
    Result<UserProfile> result = ApiResponseMapper.toUserProfile(response);
    Assert.assertTrue(result.getData().isActive(), "User should be active");
    Assert.assertTrue(result.getData().isAdmin(), "Should have admin access");
  }

  @Test(dependsOnMethods = "userShouldHaveAdminAccess")
  public void deleteUser() {
    ApiResponse response =
        adminClient
            .deleteUser(userId)
            // Assert
            .then()
            .log()
            .all()
            .statusCode(200)
            .extract()
            .as(ApiResponse.class);

    OperationResult result = OperationMapper.toDomain(response);

    Assert.assertTrue(result.isSuccess());
  }
}
