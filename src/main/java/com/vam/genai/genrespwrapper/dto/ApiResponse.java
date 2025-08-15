package com.vam.genai.genrespwrapper.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private final boolean success;
    private final String message;
    private final T data;
    private final List<String> errors;
    private final String requestId;
    private final LocalDateTime timestamp;
    private final PaginationInfo pagination;
    private final String statusCode;
    private final Object metadata;

    private ApiResponse(Builder<T> builder) {
        this.success = builder.success;
        this.message = builder.message;
        this.data = builder.data;
        this.errors = builder.errors;
        this.requestId = builder.requestId != null ? builder.requestId : UUID.randomUUID().toString();
        this.timestamp = builder.timestamp != null ? builder.timestamp : LocalDateTime.now();
        this.pagination = builder.pagination;
        this.statusCode = builder.statusCode;
        this.metadata = builder.metadata;
    }

    public static <T> Builder<T> builder() {
        return new Builder<>();
    }

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .data(data)
                .message("Operation completed successfully")
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .data(data)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<List<T>> successWithPagination(List<T> data, PaginationInfo pagination) {
        return ApiResponse.<List<T>>builder()
                .success(true)
                .data(data)
                .message("Data retrieved successfully")
                .pagination(pagination)
                .build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, List<String> errors) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .errors(errors)
                .build();
    }

    public static class Builder<T> {
        private boolean success = false;
        private String message;
        private T data;
        private List<String> errors;
        private String requestId;
        private LocalDateTime timestamp;
        private PaginationInfo pagination;
        private String statusCode;
        private Object metadata;

        private Builder() {}

        public Builder<T> success(boolean success) {
            this.success = success;
            return this;
        }

        public Builder<T> message(String message) {
            this.message = message;
            return this;
        }

        public Builder<T> data(T data) {
            this.data = data;
            return this;
        }

        public Builder<T> errors(List<String> errors) {
            this.errors = errors;
            return this;
        }

        public Builder<T> requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public Builder<T> timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder<T> pagination(PaginationInfo pagination) {
            this.pagination = pagination;
            return this;
        }

        public Builder<T> statusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        public Builder<T> metadata(Object metadata) {
            this.metadata = metadata;
            return this;
        }

        public ApiResponse<T> build() {
            if (message == null) {
                message = success ? "Operation completed successfully" : "Operation failed";
            }
            return new ApiResponse<>(this);
        }
    }

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public List<String> getErrors() { return errors; }
    public String getRequestId() { return requestId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public PaginationInfo getPagination() { return pagination; }
    public String getStatusCode() { return statusCode; }
    public Object getMetadata() { return metadata; }

    // Type-safe helper methods
    public boolean hasData() {
        return data != null;
    }

    public boolean hasErrors() {
        return errors != null && !errors.isEmpty();
    }

    public boolean hasPagination() {
        return pagination != null;
    }
}