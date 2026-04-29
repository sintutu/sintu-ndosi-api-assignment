package transport.dto;

public class ApiObjectResponse<T> {
  private boolean success;
  private String message;
  private T data;
  private String errorCode;

  public boolean isSuccess() {
    return success;
  }

  public String getMessage() {
    return message;
  }

  public T getData() {
    return data;
  }

  public String getErrorCode() {
    return errorCode;
  }
}
