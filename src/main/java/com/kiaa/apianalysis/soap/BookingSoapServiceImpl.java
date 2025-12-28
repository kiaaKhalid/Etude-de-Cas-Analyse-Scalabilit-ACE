package com.kiaa.apianalysis.soap;

import com.kiaa.apianalysis.entity.Booking;
import com.kiaa.apianalysis.service.HotelManagementService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the SOAP web service for booking operations.
 * 
 * <p>
 * This class provides the concrete implementation of booking
 * operations exposed via SOAP protocol. It delegates business logic
 * to the HotelManagementService.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Service
@WebService(endpointInterface = "com.kiaa.apianalysis.soap.BookingSoapService")
public class BookingSoapServiceImpl implements BookingSoapService {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * {@inheritDoc}
     */
    @Override
    public Booking createBooking(Booking bookingData, Long guestId, Long roomId) {
        return hotelManagementService.createBooking(bookingData, guestId, roomId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Booking getBooking(Long bookingId) {
        return hotelManagementService.retrieveBooking(bookingId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Booking> getAllBookings() {
        return hotelManagementService.retrieveAllBookings();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Booking updateBooking(Long bookingId, Booking bookingData) {
        return hotelManagementService.updateBooking(bookingId, bookingData);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteBooking(Long bookingId) {
        hotelManagementService.removeBooking(bookingId);
    }
}
