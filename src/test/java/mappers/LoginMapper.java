package mappers;

import domain.objects.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import transport.dto.LoginResponse;
import transport.dto.LoginUserResponse;

public class LoginMapper {

  private static final DateTimeFormatter FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

  public static AuthenticatedUser toDomain(LoginResponse dto) {

    LoginUserResponse userDto = dto.getUser();

    User user =
            new User(
                    userDto.getId(),
                    userDto.getEmail(),
                    Role.from(userDto.getRole()),
                    ApprovalStatus.from(userDto.getApprovalStatus()),
                    parseDate(userDto.getCreatedAt())
            );

    return new AuthenticatedUser(user, dto.getToken());
  }

  private static LocalDateTime parseDate(String value) {
    return value != null ? LocalDateTime.parse(value, FORMATTER) : null;
  }
}
