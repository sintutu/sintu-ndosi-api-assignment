package mappers;

import domain.objects.Role;
import domain.objects.UserRoleUpdated;
import transport.dto.UpdateUserRoleResponse;

public class UserRoleMapper {

  public static UserRoleUpdated toDomain(UpdateUserRoleResponse dto) {

    return new UserRoleUpdated(dto.getId(), Role.from(dto.getRole()));
  }
}
