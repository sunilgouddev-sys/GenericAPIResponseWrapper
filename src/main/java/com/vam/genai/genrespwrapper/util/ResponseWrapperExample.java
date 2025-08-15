package com.vam.genai.genrespwrapper.util;

import com.vam.genai.genrespwrapper.dto.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * Example usage of the ResponseWrapper utility class
 * Demonstrates various builder pattern implementations
 */
public class ResponseWrapperExample {
    
    // Basic success response
    public ResponseEntity<ApiResponse<String>> basicSuccess() {
        return ResponseWrapper.<String>success()
                .data("Operation completed")
                .message("Success")
                .toResponseEntity();
    }
    
    // Error response with metadata
    public ResponseEntity<ApiResponse<Object>> errorWithMetadata() {
        return ResponseWrapper.failure()
                .message("Validation failed")
                .errorCode("VALIDATION_ERROR")
                .withMetadata("field", "email")
                .withMetadata("reason", "Invalid format")
                .toResponseEntity();
    }
    
    // Conditional building example
    public ResponseEntity<ApiResponse<List<String>>> conditionalResponse(List<String> data, boolean includeMetadata) {
        return ResponseWrapper.<List<String>>success()
                .data(data)
                .message("Data retrieved")
                .when(includeMetadata, builder -> 
                    builder.withMetadata("count", data.size())
                           .withMetadata("hasData", !data.isEmpty()))
                .whenNotNull(data, builder -> 
                    builder.withMetadata("isEmpty", data.isEmpty()))
                .toResponseEntity();
    }
    
    // Complex response with chaining
    public ResponseEntity<ApiResponse<Object>> complexResponse(Object entity, String operation) {
        return ResponseWrapper.created()
                .data(entity)
                .message("Resource " + operation + " successfully")
                .withMetadata("operation", operation)
                .withMetadata("resourceType", entity.getClass().getSimpleName())
                .path("/api/resources")
                .toResponseEntity();
    }
}