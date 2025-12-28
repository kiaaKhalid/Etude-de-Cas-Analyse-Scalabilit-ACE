package com.kiaa.apianalysis.grpc;

import com.kiaa.apianalysis.entity.Booking;
import com.kiaa.apianalysis.service.HotelManagementService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * gRPC service implementation for hotel booking operations.
 * 
 * <p>
 * This class provides high-performance RPC operations for booking
 * management. It implements the service defined in booking.proto and
 * delegates business logic to the HotelManagementService.
 * </p>
 * 
 * <p>
 * gRPC server port: 9090 (configurable via application.properties)
 * </p>
 * 
 * @author KIAA Khalid
 * @version 1.0
 * @since 2025-01-01
 */
@GrpcService
public class GrpcBookingServiceImpl extends BookingServiceGrpcGrpc.BookingServiceGrpcImplBase {

    /** Service layer for hotel management operations. */
    @Autowired
    private HotelManagementService hotelManagementService;

    /**
     * Creates a new booking via gRPC.
     * 
     * @param request          the booking creation request
     * @param responseObserver the response stream observer
     */
    @Override
    public void createBooking(CreateBookingRequest request,
            StreamObserver<BookingResponse> responseObserver) {
        Booking booking = new Booking();
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setSpecialRequests(request.getSpecialRequests());

        Booking savedBooking = hotelManagementService.createBooking(
                booking, request.getGuestId(), request.getRoomId());

        responseObserver.onNext(mapToBookingResponse(savedBooking));
        responseObserver.onCompleted();
    }

    /**
     * Retrieves a booking by ID via gRPC.
     * 
     * @param request          the get booking request
     * @param responseObserver the response stream observer
     */
    @Override
    public void getBooking(GetBookingRequest request,
            StreamObserver<BookingResponse> responseObserver) {
        Booking booking = hotelManagementService.retrieveBooking(request.getBookingId());
        responseObserver.onNext(mapToBookingResponse(booking));
        responseObserver.onCompleted();
    }

    /**
     * Updates an existing booking via gRPC.
     * 
     * @param request          the update booking request
     * @param responseObserver the response stream observer
     */
    @Override
    public void updateBooking(UpdateBookingRequest request,
            StreamObserver<BookingResponse> responseObserver) {
        Booking booking = new Booking();
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());
        booking.setSpecialRequests(request.getSpecialRequests());

        Booking updatedBooking = hotelManagementService.updateBooking(
                request.getBookingId(), booking);

        responseObserver.onNext(mapToBookingResponse(updatedBooking));
        responseObserver.onCompleted();
    }

    /**
     * Deletes a booking via gRPC.
     * 
     * @param request          the delete booking request
     * @param responseObserver the response stream observer
     */
    @Override
    public void deleteBooking(DeleteBookingRequest request,
            StreamObserver<DeleteBookingResponse> responseObserver) {
        hotelManagementService.removeBooking(request.getBookingId());
        responseObserver.onNext(DeleteBookingResponse.newBuilder()
                .setIsSuccess(true)
                .build());
        responseObserver.onCompleted();
    }

    /**
     * Maps a Booking entity to a gRPC BookingResponse message.
     * 
     * @param booking the booking entity to map
     * @return the corresponding gRPC response message
     */
    private BookingResponse mapToBookingResponse(Booking booking) {
        return BookingResponse.newBuilder()
                .setBookingId(booking.getBookingId())
                .setGuest(GuestResponse.newBuilder()
                        .setGuestId(booking.getGuest().getGuestId())
                        .setLastName(booking.getGuest().getLastName())
                        .setFirstName(booking.getGuest().getFirstName())
                        .setEmailAddress(booking.getGuest().getEmailAddress())
                        .setPhoneNumber(booking.getGuest().getPhoneNumber())
                        .build())
                .setRoom(RoomResponse.newBuilder()
                        .setRoomId(booking.getRoom().getRoomId())
                        .setRoomType(booking.getRoom().getRoomType())
                        .setPricePerNight(booking.getRoom().getPricePerNight())
                        .setIsAvailable(booking.getRoom().getIsAvailable())
                        .build())
                .setCheckInDate(booking.getCheckInDate())
                .setCheckOutDate(booking.getCheckOutDate())
                .setSpecialRequests(booking.getSpecialRequests())
                .build();
    }
}
