package com.vam.genai.genrespwrapper.controller;

import com.vam.genai.genrespwrapper.dto.ApiResponse;
import com.vam.genai.genrespwrapper.service.GenericService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

/**
 * Generic REST controller providing common CRUD operations
 * Demonstrates advanced generic type implementation with consistent API design
 */
public abstract class GenericController<T, ID> extends BaseController {
    
    protected final GenericService<T, ID> service;
    
    protected GenericController(GenericService<T, ID> service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<T>>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<T> entityPage = service.findAll(pageable);
        return pagedResponse(entityPage);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<T>> findById(@PathVariable ID id) {
        Optional<T> entity = service.findById(id);
        return entity.map(this::ok)
                .orElse(notFound("Resource with id " + id + " not found"));
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<T>> create(@Valid @RequestBody T entity) {
        try {
            T savedEntity = service.save(entity);
            return created(savedEntity);
        } catch (Exception e) {
            return badRequest("Failed to create resource: " + e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<T>> update(@PathVariable ID id, @Valid @RequestBody T entity) {
        try {
            T updatedEntity = service.update(id, entity);
            return ok(updatedEntity, "Resource updated successfully");
        } catch (RuntimeException e) {
            return notFound("Failed to update resource: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable ID id) {
        try {
            service.deleteById(id);
            return noContent("Resource deleted successfully");
        } catch (Exception e) {
            return notFound("Failed to delete resource: " + e.getMessage());
        }
    }
    
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> count() {
        long count = service.count();
        return ok(count, "Total count retrieved successfully");
    }
    
    @GetMapping("/exists/{id}")
    public ResponseEntity<ApiResponse<Boolean>> exists(@PathVariable ID id) {
        boolean exists = service.existsById(id);
        return ok(exists, "Existence check completed");
    }
}