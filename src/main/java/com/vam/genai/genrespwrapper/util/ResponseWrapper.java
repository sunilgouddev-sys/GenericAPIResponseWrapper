package com.vam.genai.genrespwrapper.util;

import com.vam.genai.genrespwrapper.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Advanced Builder Pattern implementation for API Response Wrapper
 * Provides fluent interface for constructing complex response objects
 */
public class ResponseWrapper<T> {
    
    private T data;
    private String message;
    private HttpStatus status;
    private boolean success;
    private LocalDateTime timestamp;
    private Map<String, Object> metadata;
    private String errorCode;
    private String path;
    
    private ResponseWrapper() {
        this.timestamp = LocalDateTime.now();
        this.metadata = new HashMap<>();
    }
    
    // Static factory methods for different response types
    public static <T> Builder<T> success() {
        return new Builder<T>().success(true).status(HttpStatus.OK);
    }
    
    public static <T> Builder<T> failure() {
        return new Builder<T>().success(false).status(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    public static <T> Builder<T> notFound() {
        return new Builder<T>().success(false).status(HttpStatus.NOT_FOUND);
    }
    
    public static <T> Builder<T> badRequest() {
        return new Builder<T>().success(false).status(HttpStatus.BAD_REQUEST);
    }
    
    public static <T> Builder<T> created() {
        return new Builder<T>().success(true).status(HttpStatus.CREATED);
    }
    
    public static <T> Builder<T> updated() {
        return new Builder<T>().success(true).status(HttpStatus.OK);
    }
    
    public static <T> Builder<T> deleted() {
        return new Builder<T>().success(true).status(HttpStatus.NO_CONTENT);
    }
    
    public static <T> Builder<T> noContent() {
        return new Builder<T>().success(true).status(HttpStatus.NO_CONTENT);
    }
    
    // Advanced Builder with method chaining and conditional building
    public static class Builder<T> {
        private final ResponseWrapper<T> wrapper;
        
        private Builder() {
            this.wrapper = new ResponseWrapper<>();
        }
        
        public Builder<T> data(T data) {
            wrapper.data = data;
            return this;
        }
        
        public Builder<T> message(String message) {
            wrapper.message = message;
            return this;
        }
        
        public Builder<T> status(HttpStatus status) {
            wrapper.status = status;
            return this;
        }
        
        public Builder<T> success(boolean success) {
            wrapper.success = success;
            return this;
        }
        
        public Builder<T> errorCode(String errorCode) {
            wrapper.errorCode = errorCode;
            return this;
        }
        
        public Builder<T> path(String path) {
            wrapper.path = path;
            return this;
        }
        
        public Builder<T> withMetadata(String key, Object value) {
            wrapper.metadata.put(key, value);
            return this;
        }
        
        public Builder<T> withMetadata(Map<String, Object> metadata) {
            wrapper.metadata.putAll(metadata);
            return this;
        }
        
        // Conditional building methods
        public Builder<T> when(boolean condition, BuilderFunction<Builder<T>> function) {
            if (condition) {
                function.apply(this);
            }
            return this;
        }
        
        public Builder<T> whenNotNull(Object value, BuilderFunction<Builder<T>> function) {
            if (value != null) {
                function.apply(this);
            }
            return this;
        }
        
        // Terminal operations
        public ResponseEntity<ApiResponse<T>> toResponseEntity() {
            ApiResponse<T> response = ApiResponse.<T>builder()
                    .data(wrapper.data)
                    .message(wrapper.message)
                    .success(wrapper.success)
                    .timestamp(wrapper.timestamp)
                    .build();
            
            return ResponseEntity.status(wrapper.status).body(response);
        }
        
        public ResponseWrapper<T> toWrapper() {
            return wrapper;
        }
        
        public ApiResponse<T> toApiResponse() {
            return ApiResponse.<T>builder()
                    .data(wrapper.data)
                    .message(wrapper.message)
                    .success(wrapper.success)
                    .timestamp(wrapper.timestamp)
                    .build();
        }
    }
    
    @FunctionalInterface
    public interface BuilderFunction<T> {
        void apply(T builder);
    }
    
    // Getters
    public T getData() { return data; }
    public String getMessage() { return message; }
    public HttpStatus getStatus() { return status; }
    public boolean isSuccess() { return success; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Map<String, Object> getMetadata() { return metadata; }
    public String getErrorCode() { return errorCode; }
    public String getPath() { return path; }
}