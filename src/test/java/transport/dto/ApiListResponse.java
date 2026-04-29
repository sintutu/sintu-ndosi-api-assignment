package transport.dto;

import java.util.List;

/**
 * Generic API response wrapper for handling success, error messages, and data. 🟦ApiResponse<T> *
 * Mirrors API inconsistencies * Allows nulls / weird states * Not trustworthy 👉 “what came over
 * the wire”
 *
 * @param <T>
 */
public class ApiListResponse<T> {

  private boolean success;
  private String message;
  private List<T> data;
  private String errorCode;

  public boolean isSuccess() {
    return success;
  }

  public String getMessage() {
    return message;
  }

  public List<T> getData() {
    return data;
  }

  public String getErrorCode() {
    return errorCode;
  }
}
