package com.kiaa.apianalysis.controller.rest;

import com.kiaa.apianalysis.entity.Room;
import com.kiaa.apianalysis.service.HotelManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST API controller for managing hotel rooms.
 * 
 * <p>
 * This controller exposes RESTful endpoints for room management
 * operations. It allows adding new rooms to the hotel inventory.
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
public class RoomController {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * Adds a new room to the hotel inventory.
     * 
     * @param roomData the room information from request body
     * @return the created room with generated ID
     */
    @PostMapping("/rooms")
    public Room createRoom(@RequestBody Room roomData) {
        return hotelManagementService.addRoom(roomData);
    }
}
