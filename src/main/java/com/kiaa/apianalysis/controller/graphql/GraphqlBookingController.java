package com.kiaa.apianalysis.controller.graphql;

import com.kiaa.apianalysis.entity.Booking;
import com.kiaa.apianalysis.service.HotelManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL controller for managing hotel bookings.
 * 
 * <p>
 * This controller handles GraphQL queries and mutations for booking
 * operations. It is part of the API performance comparison study
 * alongside REST, SOAP, and gRPC implementations.
 * </p>
 * 
 * <p>
 * Available operations:
 * </p>
 * <ul>
 * <li>Query: getBooking(id) - Retrieve a booking by ID</li>
 * <li>Query: getAllBookings - Retrieve all bookings</li>
 * <li>Mutation: createBooking - Create a new booking</li>
 * <li>Mutation: updateBooking - Update an existing booking</li>
 * <li>Mutation: deleteBooking - Delete a booking</li>
 * </ul>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Controller
public class GraphqlBookingController {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * Retrieves a booking by its unique identifier.
     * 
     * @param bookingId the unique identifier of the booking
     * @return the requested booking
     */
    @QueryMapping
    public Booking getBooking(@Argument Long bookingId) {
        return hotelManagementService.retrieveBooking(bookingId);
    }

    /**
     * Retrieves all bookings in the system.
     * 
     * @return list of all bookings
     */
    @QueryMapping
    public List<Booking> getAllBookings() {
        return hotelManagementService.retrieveAllBookings();
    }

    /**
     * Creates a new booking for a guest and room.
     * 
     * @param bookingInput the booking details
     * @param guestId      the ID of the guest making the booking
     * @param roomId       the ID of the room to book
     * @return the created booking with generated ID
     */
    @MutationMapping
    public Booking createBooking(
            @Argument BookingInput bookingInput,
            @Argument Long guestId,
            @Argument Long roomId) {
        Booking booking = new Booking();
        booking.setCheckInDate(bookingInput.checkInDate());
        booking.setCheckOutDate(bookingInput.checkOutDate());
        booking.setSpecialRequests(bookingInput.specialRequests());
        return hotelManagementService.createBooking(booking, guestId, roomId);
    }

    /**
     * Updates an existing booking with new details.
     * 
     * @param bookingId    the unique identifier of the booking to update
     * @param bookingInput the new booking details
     * @return the updated booking
     */
    @MutationMapping
    public Booking updateBooking(
            @Argument Long bookingId,
            @Argument BookingInput bookingInput) {
        Booking booking = new Booking();
        booking.setCheckInDate(bookingInput.checkInDate());
        booking.setCheckOutDate(bookingInput.checkOutDate());
        booking.setSpecialRequests(bookingInput.specialRequests());
        return hotelManagementService.updateBooking(bookingId, booking);
    }

    /**
     * Deletes a booking from the system.
     * 
     * @param bookingId the unique identifier of the booking to delete
     * @return true if deletion was successful
     */
    @MutationMapping
    public Boolean deleteBooking(@Argument Long bookingId) {
        hotelManagementService.removeBooking(bookingId);
        return true;
    }

    /**
     * Record class for booking input data in GraphQL mutations.
     * 
     * @param checkInDate     the check-in date (YYYY-MM-DD format)
     * @param checkOutDate    the check-out date (YYYY-MM-DD format)
     * @param specialRequests any special requests from the guest
     */
    record BookingInput(String checkInDate, String checkOutDate, String specialRequests) {
    }
}
