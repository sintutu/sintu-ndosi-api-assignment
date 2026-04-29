package transport.dto;

public class ApproveUserResponse {

  private String id;
  private String firstName;
  private String lastName;
  private String email;
  private String approvalStatus;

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

  public String getApprovalStatus() {
    return approvalStatus;
  }
}
