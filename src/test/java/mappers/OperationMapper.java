package mappers;

import domain.objects.OperationResult;
import transport.dto.ApiResponse;

public class OperationMapper {

  public static OperationResult toDomain(ApiResponse dto) {
    return new OperationResult(dto.isSuccess(), dto.getMessage());
  }
}
