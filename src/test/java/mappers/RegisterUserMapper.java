package mappers;

import domain.objects.ApprovalStatus;
import domain.objects.RegisteredUser;
import java.time.Instant;

/**
 * * Maps the API response for user registration to the domain model. 🔹 RegisterUserMapper
 *
 * <p>Because: - We want to decouple our domain model from the API response structure - We want to
 * encapsulate the mapping logic in one place
 *
 * <p>👉 Single Responsibility Principle
 */
public class RegisterUserMapper {

  public static RegisteredUser toDomain(transport.dto.RegisterUserResponse dto) {

    return new RegisteredUser(
        dto.getId(),
        dto.getFirstName(),
        dto.getLastName(),
        dto.getEmail(),
        dto.getGroupId(),
        dto.getGroupName(),
        ApprovalStatus.from(dto.getApprovalStatus()),
        Instant.parse(dto.getCreatedAt()));
  }
}
