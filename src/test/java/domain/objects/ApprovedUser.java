package domain.objects;

public class ApprovedUser {

  private final String id;
  private final String email;
  private final ApprovalStatus approvalStatus;

  public ApprovedUser(String id, String email, ApprovalStatus approvalStatus) {
    this.id = id;
    this.email = email;
    this.approvalStatus = approvalStatus;
  }

  public String getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public ApprovalStatus getApprovalStatus() {
    return approvalStatus;
  }

  public boolean isApproved() {
    return approvalStatus == ApprovalStatus.APPROVED;
  }
}
