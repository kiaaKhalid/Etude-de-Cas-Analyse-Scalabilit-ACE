package com.kiaa.apianalysis.controller.rest;

import com.kiaa.apianalysis.entity.Booking;
import com.kiaa.apianalysis.service.HotelManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API controller for managing hotel bookings.
 * 
 * <p>
 * This controller exposes RESTful endpoints for CRUD operations
 * on bookings. It is part of the API performance comparison study
 * alongside SOAP, GraphQL, and gRPC implementations.
 * </p>
 * 
 * <p>
 * Base path: {@code /api/rest}
 * </p>
 * 
 * <p>
 * Available endpoints:
 * </p>
 * <ul>
 * <li>POST /reservations - Create a new booking</li>
 * <li>GET /reservations/{id} - Get booking by ID</li>
 * <li>GET /reservations - Get all bookings</li>
 * <li>PUT /reservations/{id} - Update a booking</li>
 * <li>DELETE /reservations/{id} - Delete a booking</li>
 * </ul>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@RestController
@RequestMapping("/api/rest")
public class RestBookingController {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * Creates a new booking for a guest and room.
     * 
     * @param bookingData the booking details from request body
     * @param guestId     the ID of the guest making the booking
     * @param roomId      the ID of the room to book
     * @return the created booking with generated ID
     */
    @PostMapping("/reservations")
    public Booking createBooking(
            @RequestBody Booking bookingData,
            @RequestParam Long guestId,
            @RequestParam Long roomId) {
        return hotelManagementService.createBooking(bookingData, guestId, roomId);
    }

    /**
     * Retrieves a booking by its unique identifier.
     * 
     * @param bookingId the unique identifier of the booking
     * @return the requested booking
     */
    @GetMapping("/reservations/{bookingId}")
    public Booking getBookingById(@PathVariable Long bookingId) {
        return hotelManagementService.retrieveBooking(bookingId);
    }

    /**
     * Retrieves all bookings in the system.
     * 
     * @return list of all bookings
     */
    @GetMapping("/reservations")
    public List<Booking> getAllBookings() {
        return hotelManagementService.retrieveAllBookings();
    }

    /**
     * Updates an existing booking with new details.
     * 
     * @param bookingId   the unique identifier of the booking to update
     * @param bookingData the new booking details
     * @return the updated booking
     */
    @PutMapping("/reservations/{bookingId}")
    public Booking updateBooking(
            @PathVariable Long bookingId,
            @RequestBody Booking bookingData) {
        return hotelManagementService.updateBooking(bookingId, bookingData);
    }

    /**
     * Deletes a booking from the system.
     * 
     * @param bookingId the unique identifier of the booking to delete
     */
    @DeleteMapping("/reservations/{bookingId}")
    public void deleteBooking(@PathVariable Long bookingId) {
        hotelManagementService.removeBooking(bookingId);
    }
}
