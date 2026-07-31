package com.airtribe.learntrack.repository;

import java.util.List;

/**
 * Generic Repository interface for CRUD operations.
 * Defines the contract for data access objects.
 */
public interface Repository<T, ID> {
    /**
     * Save an entity
     */
    void save(T entity);

    /**
     * Find entity by ID
     */
    T findById(ID id);

    /**
     * Find all entities
     */
    List<T> findAll();

    /**
     * Update an entity
     */
    void update(T entity);

    /**
     * Delete an entity
     */
    void delete(T entity);

    /**
     * Check if entity exists by ID
     */
    boolean existsById(ID id);
}
