package com.kiaa.apianalysis.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entity class representing a hotel booking (reservation).
 * 
 * <p>
 * This entity links a guest to a room for a specific date range.
 * It also stores any special requests or preferences the guest may have
 * for their stay.
 * </p>
 * 
 * <p>
 * The booking system supports CRUD operations through multiple
 * API protocols: REST, SOAP, GraphQL, and gRPC for performance
 * comparison analysis.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Entity
@Table(name = "booking")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    /**
     * Unique identifier for the booking.
     * Auto-generated using database identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long bookingId;

    /**
     * The guest who made this booking.
     * Many bookings can be associated with a single guest.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    /**
     * The room reserved for this booking.
     * Many bookings can reference the same room over time.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    /**
     * Check-in date for the booking.
     * Format: ISO 8601 date string (YYYY-MM-DD)
     */
    @Column(name = "check_in_date", nullable = false)
    private String checkInDate;

    /**
     * Check-out date for the booking.
     * Format: ISO 8601 date string (YYYY-MM-DD)
     */
    @Column(name = "check_out_date", nullable = false)
    private String checkOutDate;

    /**
     * Special requests or preferences from the guest.
     * Examples: "Ocean view", "High floor", "Extra pillows"
     */
    @Column(name = "special_requests")
    private String specialRequests;
}
