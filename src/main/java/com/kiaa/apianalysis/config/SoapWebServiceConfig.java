package com.kiaa.apianalysis.config;

import com.kiaa.apianalysis.soap.BookingSoapService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Apache CXF SOAP web services.
 * 
 * <p>
 * This configuration sets up the SOAP endpoint for the booking
 * service using Apache CXF framework integrated with Spring Boot.
 * </p>
 * 
 * <p>
 * SOAP endpoint path: {@code /soap-api/bookings}
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@Configuration
public class SoapWebServiceConfig {

    /** Apache CXF Bus instance for managing web services. */
    @Autowired
    private Bus cxfBus;

    /** The booking SOAP service implementation. */
    @Autowired
    private BookingSoapService bookingSoapService;

    /**
     * Creates and publishes the SOAP endpoint for booking operations.
     * 
     * @return the configured SOAP endpoint
     */
    @Bean
    public Endpoint bookingEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(cxfBus, bookingSoapService);
        endpoint.publish("/bookings");
        return endpoint;
    }
}
