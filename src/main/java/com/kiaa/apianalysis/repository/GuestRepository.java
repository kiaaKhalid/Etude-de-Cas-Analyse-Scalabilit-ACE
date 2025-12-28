package com.kiaa.apianalysis.repository;

import com.kiaa.apianalysis.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Guest entity database operations.
 * 
 * <p>
 * This interface provides CRUD operations for guest entities
 * using Spring Data JPA. It manages hotel guest data persistence
 * and retrieval operations.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    // Spring Data JPA provides default CRUD operations
    // Custom query methods can be added here as needed
}
