package mappers;

import domain.objects.Group;
import java.time.LocalDate;
import transport.dto.GroupResponse;

public class GroupMapper {

  public static Group toDomain(GroupResponse dto) {

    int maxCapacity = dto.getMaxCapacity() != null ? dto.getMaxCapacity() : 0;

    return new Group(
        dto.getId(),
        dto.getName(),
        dto.getDescription(),
        dto.getYear(),
        LocalDate.parse(dto.getStartDate()),
        maxCapacity,
        dto.getCurrentCount());
  }
}
