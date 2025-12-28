package com.kiaa.apianalysis.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entity class representing a hotel room.
 * 
 * <p>
 * This entity stores information about hotel rooms including their type,
 * nightly rate, and availability status. It serves as a core domain object
 * for the hotel booking system.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Entity
@Table(name = "room")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    /**
     * Unique identifier for the room.
     * Auto-generated using database identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long roomId;

    /**
     * Type classification of the room.
     * Examples: "Single", "Double", "Suite", "Deluxe"
     */
    @Column(name = "room_type", nullable = false)
    private String roomType;

    /**
     * Price per night for the room in the default currency.
     */
    @Column(name = "price_per_night", nullable = false)
    private Double pricePerNight;

    /**
     * Indicates whether the room is currently available for booking.
     * True if available, false if occupied or under maintenance.
     */
    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable;
}
