package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.error;

import java.time.LocalDateTime;

public class ApiErrorResponse {

    private int errorStatus;
    private String error;
    private String errorMessage;
    private LocalDateTime errorTimestamp;

    public ApiErrorResponse(int errorStatus, String error, String errorMessage, LocalDateTime errorTimestamp) {
        this.errorStatus = errorStatus;
        this.error = error;
        this.errorMessage = errorMessage;
        this.errorTimestamp = errorTimestamp;
    }

    public int getErrorStatus() {
        return errorStatus;
    }

    public String getError() {
        return error;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public LocalDateTime getErrorTimestamp() {
        return errorTimestamp;
    }
}
