package mappers;

import domain.objects.Role;
import domain.objects.UserProfile;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import transport.dto.ProfileResponse;

public class ProfileMapper {

  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

  public static UserProfile toDomain(ProfileResponse dto) {

    return new UserProfile(
        dto.getId(),
        dto.getEmail(),
        Role.from(dto.getRole()),
        toBoolean(dto.getIsActive()),
        parseDate(dto.getCreatedAt()));
  }

  private static boolean toBoolean(Integer value) {
    return value != null && value == 1;
  }

  private static LocalDateTime parseDate(String value) {
    return value != null ? LocalDateTime.parse(value, FORMATTER) : null;
  }
}
