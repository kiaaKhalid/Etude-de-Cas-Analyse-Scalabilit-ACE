package com.kiaa.apianalysis.soap;

import com.kiaa.apianalysis.entity.Booking;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

/**
 * SOAP web service interface for booking operations.
 * 
 * <p>
 * This interface defines the contract for SOAP-based booking
 * management operations. It is part of the API performance comparison
 * study alongside REST, GraphQL, and gRPC implementations.
 * </p>
 * 
 * <p>
 * WSDL available at: {@code /soap-api/bookings?wsdl}
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@WebService
public interface BookingSoapService {

    /**
     * Creates a new booking for a guest and room.
     * 
     * @param bookingData the booking details
     * @param guestId     the ID of the guest making the booking
     * @param roomId      the ID of the room to book
     * @return the created booking with generated ID
     */
    @WebMethod
    Booking createBooking(
            @WebParam(name = "bookingData") Booking bookingData,
            @WebParam(name = "guestId") Long guestId,
            @WebParam(name = "roomId") Long roomId);

    /**
     * Retrieves a booking by its unique identifier.
     * 
     * @param bookingId the unique identifier of the booking
     * @return the requested booking
     */
    @WebMethod
    Booking getBooking(@WebParam(name = "bookingId") Long bookingId);

    /**
     * Retrieves all bookings in the system.
     * 
     * @return list of all bookings
     */
    @WebMethod
    List<Booking> getAllBookings();

    /**
     * Updates an existing booking with new details.
     * 
     * @param bookingId   the unique identifier of the booking to update
     * @param bookingData the new booking details
     * @return the updated booking
     */
    @WebMethod
    Booking updateBooking(
            @WebParam(name = "bookingId") Long bookingId,
            @WebParam(name = "bookingData") Booking bookingData);

    /**
     * Deletes a booking from the system.
     * 
     * @param bookingId the unique identifier of the booking to delete
     */
    @WebMethod
    void deleteBooking(@WebParam(name = "bookingId") Long bookingId);
}
