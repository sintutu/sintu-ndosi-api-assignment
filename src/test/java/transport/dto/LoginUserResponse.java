package transport.dto;

public class LoginUserResponse {

  private String id;
  private String firstName;
  private String lastName;
  private String email;
  private String role;
  private String groupId;
  private String groupName;
  private String approvalStatus;
  private String createdAt;
  private String updatedAt;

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

  public String getRole() {
    return role;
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

  public String getUpdatedAt() {
    return updatedAt;
  }
}
