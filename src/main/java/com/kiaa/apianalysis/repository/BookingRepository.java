package com.kiaa.apianalysis.repository;

import com.kiaa.apianalysis.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Booking entity database operations.
 * 
 * <p>
 * This interface provides CRUD operations for booking entities
 * using Spring Data JPA. It serves as the data access layer for
 * hotel reservations across all API protocols (REST, SOAP, GraphQL, gRPC).
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Spring Data JPA provides default CRUD operations
    // Custom query methods can be added here as needed
}
