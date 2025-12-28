package com.kiaa.apianalysis.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entity class representing a hotel guest.
 * 
 * <p>
 * This entity stores personal information about guests who make
 * reservations at the hotel. It includes contact details for
 * communication and booking confirmation purposes.
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Entity
@Table(name = "guest")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Guest {

    /**
     * Unique identifier for the guest.
     * Auto-generated using database identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "guest_id")
    private Long guestId;

    /**
     * Last name (surname) of the guest.
     */
    @Column(name = "last_name", nullable = false)
    private String lastName;

    /**
     * First name of the guest.
     */
    @Column(name = "first_name", nullable = false)
    private String firstName;

    /**
     * Email address for guest communication and booking confirmations.
     */
    @Column(name = "email_address", nullable = false, unique = true)
    private String emailAddress;

    /**
     * Phone number for urgent contact and verification.
     */
    @Column(name = "phone_number")
    private String phoneNumber;
}
