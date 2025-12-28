package com.kiaa.apianalysis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the API Scalability Analysis application.
 * 
 * <p>
 * This Spring Boot application provides a comprehensive comparison
 * of different API protocols for hotel booking operations:
 * </p>
 * 
 * <ul>
 * <li><b>REST</b> - RESTful API at /api/rest</li>
 * <li><b>SOAP</b> - Web service at /soap-api/bookings</li>
 * <li><b>GraphQL</b> - GraphQL endpoint at /graphql</li>
 * <li><b>gRPC</b> - High-performance RPC at port 9090</li>
 * </ul>
 * 
 * <p>
 * The application is designed to analyze and compare the scalability
 * and performance characteristics of modern API technologies through
 * a real-world hotel management use case.
 * </p>
 * 
 * <h3>Technology Stack</h3>
 * <ul>
 * <li>Spring Boot 3.2.0</li>
 * <li>MySQL Database</li>
 * <li>Apache CXF (SOAP)</li>
 * <li>Spring GraphQL</li>
 * <li>gRPC with Protocol Buffers</li>
 * </ul>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@SpringBootApplication
public class ApiScalabilityAnalysisApplication {

    /**
     * Application entry point.
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiScalabilityAnalysisApplication.class, args);
    }
}
