package com.vam.genai.genrespwrapper.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Generic service interface providing common CRUD operations
 * Demonstrates advanced generic type implementation
 */
public interface GenericService<T, ID> {
    
    /**
     * Find all entities with pagination
     */
    Page<T> findAll(Pageable pageable);
    
    /**
     * Find all entities
     */
    List<T> findAll();
    
    /**
     * Find entity by ID
     */
    Optional<T> findById(ID id);
    
    /**
     * Save entity
     */
    T save(T entity);
    
    /**
     * Update entity
     */
    T update(ID id, T entity);
    
    /**
     * Delete entity by ID
     */
    void deleteById(ID id);
    
    /**
     * Check if entity exists by ID
     */
    boolean existsById(ID id);
    
    /**
     * Count all entities
     */
    long count();
}