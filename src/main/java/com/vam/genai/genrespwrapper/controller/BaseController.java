package com.vam.genai.genrespwrapper.controller;

import com.vam.genai.genrespwrapper.dto.ApiResponse;
import com.vam.genai.genrespwrapper.dto.PaginationInfo;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

public abstract class BaseController {

    // Generic success response methods
    protected <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    protected <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return ResponseEntity.ok(ApiResponse.success(data, message));
    }

    protected <T> ResponseEntity<ApiResponse<T>> created(T data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<T>builder()
                        .success(true)
                        .data(data)
                        .message("Resource created successfully")
                        .statusCode(HttpStatus.CREATED.name())
                        .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> created(T data, String message) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<T>builder()
                        .success(true)
                        .data(data)
                        .message(message)
                        .statusCode(HttpStatus.CREATED.name())
                        .build());
    }

    protected ResponseEntity<ApiResponse<String>> noContent(String message) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(ApiResponse.<String>builder()
                        .success(true)
                        .message(message)
                        .statusCode(HttpStatus.NO_CONTENT.name())
                        .build());
    }

    // Generic paginated response
    protected <T> ResponseEntity<ApiResponse<List<T>>> pagedResponse(Page<T> page) {
        return pagedResponse(page, "Data retrieved successfully");
    }

    protected <T> ResponseEntity<ApiResponse<List<T>>> pagedResponse(Page<T> page, String message) {
        PaginationInfo pagination = new PaginationInfo(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );

        return ResponseEntity.ok(
                ApiResponse.successWithPagination(page.getContent(), pagination)
        );
    }

    // Generic error response methods
    protected <T> ResponseEntity<ApiResponse<T>> badRequest(String message) {
        return ResponseEntity.badRequest()
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(message)
                        .statusCode(HttpStatus.BAD_REQUEST.name())
                        .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> badRequest(String message, List<String> errors) {
        return ResponseEntity.badRequest()
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(message)
                        .errors(errors)
                        .statusCode(HttpStatus.BAD_REQUEST.name())
                        .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(message)
                        .statusCode(HttpStatus.NOT_FOUND.name())
                        .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> conflict(String message) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(message)
                        .statusCode(HttpStatus.CONFLICT.name())
                        .build());
    }

    protected <T> ResponseEntity<ApiResponse<T>> internalServerError(String message) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(message)
                        .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.name())
                        .build());
    }

    // Generic response with metadata
    protected <T> ResponseEntity<ApiResponse<T>> okWithMetadata(T data, Object metadata) {
        return ResponseEntity.ok(
                ApiResponse.<T>builder()
                        .success(true)
                        .data(data)
                        .message("Operation completed successfully")
                        .metadata(metadata)
                        .statusCode(HttpStatus.OK.name())
                        .build()
        );
    }

    // Utility method for consistent error handling
    protected <T> ResponseEntity<ApiResponse<T>> handleException(Exception e, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(ApiResponse.<T>builder()
                        .success(false)
                        .message(e.getMessage())
                        .statusCode(status.name())
                        .build());
    }
}