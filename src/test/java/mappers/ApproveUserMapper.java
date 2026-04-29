package mappers;

import domain.objects.ApprovalStatus;
import domain.objects.ApprovedUser;
import transport.dto.ApproveUserResponse;

public class ApproveUserMapper {

  public static ApprovedUser toDomain(ApproveUserResponse dto) {

    return new ApprovedUser(
        dto.getId(), dto.getEmail(), ApprovalStatus.from(dto.getApprovalStatus()));
  }
}
