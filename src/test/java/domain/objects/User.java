package domain.objects;

import java.time.LocalDateTime;

public class User {

  private final String id;
  private final String email;
  private final Role role;
  private final ApprovalStatus approvalStatus;
  private final LocalDateTime createdAt;

  public User(
      String id, String email, Role role, ApprovalStatus approvalStatus, LocalDateTime createdAt) {

    this.id = id;
    this.email = email;
    this.role = role;
    this.approvalStatus = approvalStatus;
    this.createdAt = createdAt;
  }

  public String getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public Role getRole() {
    return role;
  }

  public ApprovalStatus getApprovalStatus() {
    return approvalStatus;
  }

  public boolean isAdmin() {
    return role == Role.ADMIN;
  }
}
