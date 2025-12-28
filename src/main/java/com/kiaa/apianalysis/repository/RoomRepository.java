package com.kiaa.apianalysis.repository;

import com.kiaa.apianalysis.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Room entity database operations.
 * 
 * <p>
 * This interface provides CRUD operations for room entities
 * using Spring Data JPA. It extends JpaRepository to inherit
 * standard database operations without implementation.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    // Spring Data JPA provides default CRUD operations
    // Custom query methods can be added here as needed
}
