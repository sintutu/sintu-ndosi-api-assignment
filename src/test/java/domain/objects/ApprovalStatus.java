package domain.objects;

/**
 * * Represents the approval status of a registered user. 🔹 ApprovalStatus enum Because spec +
 * response shows: "approvalStatus": "pending"
 *
 * <p>👉 That’s not a free string — it’s a finite state machine
 */
public enum ApprovalStatus {
  PENDING,
  APPROVED,
  REJECTED;

  public static ApprovalStatus from(String value) {
    return ApprovalStatus.valueOf(value.toUpperCase());
  }
}
