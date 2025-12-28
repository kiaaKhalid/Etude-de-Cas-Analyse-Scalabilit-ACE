package com.kiaa.apianalysis.service;

import com.kiaa.apianalysis.entity.Booking;
import com.kiaa.apianalysis.entity.Guest;
import com.kiaa.apianalysis.entity.Room;
import com.kiaa.apianalysis.repository.BookingRepository;
import com.kiaa.apianalysis.repository.GuestRepository;
import com.kiaa.apianalysis.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for hotel management operations.
 * 
 * <p>
 * This service class provides business logic for managing hotel
 * bookings, guests, and rooms. It acts as an intermediary between
 * the controllers (REST, GraphQL, SOAP, gRPC) and the data repositories.
 * </p>
 * 
 * <p>
 * The service supports the following operations:
 * </p>
 * <ul>
 * <li>Create, read, update, and delete bookings</li>
 * <li>Register new guests</li>
 * <li>Add new rooms to the hotel inventory</li>
 * </ul>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Service
public class HotelManagementService {

    /** Repository for booking data access operations. */
    @Autowired
    private BookingRepository bookingRepository;

    /** Repository for guest data access operations. */
    @Autowired
    private GuestRepository guestRepository;

    /** Repository for room data access operations. */
    @Autowired
    private RoomRepository roomRepository;

    /**
     * Creates a new booking for a guest in a specific room.
     * 
     * @param bookingData the booking details (dates, preferences)
     * @param guestId     the unique identifier of the guest
     * @param roomId      the unique identifier of the room
     * @return the created booking with generated ID
     * @throws RuntimeException if guest or room is not found
     */
    public Booking createBooking(Booking bookingData, Long guestId, Long roomId) {
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new RuntimeException("Guest not found with ID: " + guestId));
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found with ID: " + roomId));

        bookingData.setGuest(guest);
        bookingData.setRoom(room);
        return bookingRepository.save(bookingData);
    }

    /**
     * Retrieves a booking by its unique identifier.
     * 
     * @param bookingId the unique identifier of the booking
     * @return the found booking
     * @throws RuntimeException if booking is not found
     */
    public Booking retrieveBooking(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
    }

    /**
     * Retrieves all bookings in the system.
     * 
     * @return list of all bookings
     */
    public List<Booking> retrieveAllBookings() {
        return bookingRepository.findAll();
    }

    /**
     * Updates an existing booking with new details.
     * 
     * @param bookingId          the unique identifier of the booking to update
     * @param updatedBookingData the new booking details
     * @return the updated booking
     * @throws RuntimeException if booking is not found
     */
    public Booking updateBooking(Long bookingId, Booking updatedBookingData) {
        Booking existingBooking = retrieveBooking(bookingId);
        existingBooking.setCheckInDate(updatedBookingData.getCheckInDate());
        existingBooking.setCheckOutDate(updatedBookingData.getCheckOutDate());
        existingBooking.setSpecialRequests(updatedBookingData.getSpecialRequests());
        return bookingRepository.save(existingBooking);
    }

    /**
     * Removes a booking from the system.
     * 
     * @param bookingId the unique identifier of the booking to remove
     */
    public void removeBooking(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }

    /**
     * Registers a new guest in the system.
     * 
     * @param guestData the guest information to register
     * @return the registered guest with generated ID
     */
    public Guest registerGuest(Guest guestData) {
        return guestRepository.save(guestData);
    }

    /**
     * Adds a new room to the hotel inventory.
     * 
     * @param roomData the room information to add
     * @return the added room with generated ID
     */
    public Room addRoom(Room roomData) {
        return roomRepository.save(roomData);
    }
}
