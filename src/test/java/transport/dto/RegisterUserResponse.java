package transport.dto;

/**
 * * DTO for the response of the user registration endpoint. ❗ Why this name?
 *
 * <p>👉 RegisterUserResponse instead of UserResponse
 *
 * <p>Because:
 *
 * <p>It reflects endpoint context The shape is not globally reusable OpenAPI confirms it’s not
 * identical to User
 *
 * <p>👉 This avoids accidental reuse later
 */
public class RegisterUserResponse {

  private String id;
  private String firstName;
  private String lastName;
  private String email;
  private String groupId;
  private String groupName;
  private String approvalStatus;
  private String createdAt;

  public String getId() {
    return id;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getEmail() {
    return email;
  }

  public String getGroupId() {
    return groupId;
  }

  public String getGroupName() {
    return groupName;
  }

  public String getApprovalStatus() {
    return approvalStatus;
  }

  public String getCreatedAt() {
    return createdAt;
  }
}
