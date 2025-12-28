package com.kiaa.apianalysis.controller.rest;

import com.kiaa.apianalysis.entity.Guest;
import com.kiaa.apianalysis.service.HotelManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST API controller for managing hotel guests.
 * 
 * <p>
 * This controller exposes RESTful endpoints for guest registration
 * operations. It allows registering new guests in the system.
 * </p>
 * 
 * <p>
 * Base path: {@code /api/rest}
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@RestController
@RequestMapping("/api/rest")
public class GuestController {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * Registers a new guest in the system.
     * 
     * @param guestData the guest information from request body
     * @return the registered guest with generated ID
     */
    @PostMapping("/guests")
    public Guest registerGuest(@RequestBody Guest guestData) {
        return hotelManagementService.registerGuest(guestData);
    }
}
