package transport.dto;

import java.util.List;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private List<T> data;
    private String errorCode;
}
