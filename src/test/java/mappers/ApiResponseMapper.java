package mappers;

import domain.objects.*;
import java.util.List;
import transport.dto.*;

/**
 * Maps API responses to domain objects, handling success and error cases. * 🟨 ApiResponseMapper
 * The only place where transport meets domain 👉 Converts unsafe → safe
 */
public class ApiResponseMapper {

  /**
   * * Converts an ApiResponse containing GroupResponse objects into a Result containing Group
   * domain objects. * Handles both success and failure cases, ensuring that the domain layer only
   * receives valid states. * 🟨 toGroupResult * Enforces: * success → has data * failure → has
   * error * 👉 Removes invalid states
   *
   * @param response The ApiResponse to convert
   * @return A Result containing a list of Group objects if successful, or an error message and code
   *     if failed
   */
  public static Result<List<Group>> toGroupResult(ApiListResponse<GroupResponse> response) {

    if (response.isSuccess()) {
      List<Group> groups = response.getData().stream().map(GroupMapper::toDomain).toList();
      return Result.success(groups, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }

  public static Result<RegisteredUser> toRegisteredUser(
      ApiObjectResponse<RegisterUserResponse> response) {
    if (response.isSuccess()) {
      RegisteredUser mappedResponse = RegisterUserMapper.toDomain(response.getData());
      return Result.success(mappedResponse, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }

  public static Result<ApprovedUser> toApprovedUser(
      ApiObjectResponse<ApproveUserResponse> response) {
    if (response.isSuccess()) {
      ApprovedUser mappedResponse = ApproveUserMapper.toDomain(response.getData());
      return Result.success(mappedResponse, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }

  public static Result<UserRoleUpdated> toUpdatedRole(
      ApiObjectResponse<UpdateUserRoleResponse> response) {
    if (response.isSuccess()) {
      UserRoleUpdated mappedResponse = UserRoleMapper.toDomain(response.getData());
      return Result.success(mappedResponse, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }

  public static Result<AuthenticatedUser> toAuthenticatedUser(
      ApiObjectResponse<LoginResponse> response) {
    if (response.isSuccess()) {
      AuthenticatedUser mappedResponse = LoginMapper.toDomain(response.getData());
      return Result.success(mappedResponse, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }

  public static Result<UserProfile> toUserProfile(ApiObjectResponse<ProfileResponse> response) {
    if (response.isSuccess()) {
      UserProfile mappedResponse = ProfileMapper.toDomain(response.getData());
      return Result.success(mappedResponse, response.getMessage());
    }

    return Result.failure(response.getMessage(), response.getErrorCode());
  }
}
