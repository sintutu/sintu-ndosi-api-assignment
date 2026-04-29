package domain.objects;

import java.time.Instant;

/**
 * * Represents a user who has registered for an account. 🔹 RegisteredUser (not User)
 *
 * <p>Because:
 *
 * <p>This is not a generic user It has lifecycle state (pending) It comes from /register
 *
 * <p>👉 Name encodes context
 */
public class RegisteredUser {

  private final String id;
  private final String firstName;
  private final String lastName;
  private final String email;
  private final String groupId;
  private final String groupName;
  private final ApprovalStatus approvalStatus;
  private final Instant createdAt;

  public RegisteredUser(
      String id,
      String firstName,
      String lastName,
      String email,
      String groupId,
      String groupName,
      ApprovalStatus approvalStatus,
      Instant createdAt) {

    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.groupId = groupId;
    this.groupName = groupName;
    this.approvalStatus = approvalStatus;
    this.createdAt = createdAt;
  }

  public String getId() {
    return id;
  }

  public String getGroupId() {
    return groupId;
  }

  public ApprovalStatus getApprovalStatus() {
    return approvalStatus;
  }

  public boolean isPendingApproval() {
    return approvalStatus == ApprovalStatus.PENDING;
  }
}
