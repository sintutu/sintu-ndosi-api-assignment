package domain.objects;

/**
 * Represents the result of an operation, encapsulating success status, data, message, and error
 * code. 🟩 Result<T> * Enforces: * success → has data * failure → has error 👉 Removes invalid
 * states
 *
 * @param <T>
 */
public class Result<T> {

  private final boolean success;
  private final T data;
  private final String message;
  private final String errorCode;

  private Result(boolean success, T data, String message, String errorCode) {
    this.success = success;
    this.data = data;
    this.message = message;
    this.errorCode = errorCode;
  }

  public static <T> Result<T> success(T data, String message) {
    return new Result<>(true, data, message, null);
  }

  public static <T> Result<T> failure(String message, String errorCode) {
    return new Result<>(false, null, message, errorCode);
  }

  public boolean isSuccess() {
    return success;
  }

  public T getData() {
    return data;
  }

  public String getMessage() {
    return message;
  }

  public String getErrorCode() {
    return errorCode;
  }
}
