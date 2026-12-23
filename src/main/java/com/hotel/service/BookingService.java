
package com.hotel.service;

import com.hotel.model.Booking;
import com.hotel.model.Room;
import com.hotel.repository.BookingRepository;
import com.hotel.repository.RoomRepository;
import com.hotel.repository.CustomerRepository;
import com.hotel.util.ReceiptGenerator;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BookingService {

    private final BookingRepository bookingRepository =
            new BookingRepository();

    private final RoomRepository roomRepository =
            new RoomRepository();

    private final CustomerRepository customerRepository =
            new CustomerRepository();

    private final ReceiptGenerator receiptGenerator =
            new ReceiptGenerator();

    // Create booking after validation
    public void createBooking(int customerId, int roomId,
                              LocalDate checkIn,
                              LocalDate checkOut,
                              int numberOfGuests)
            throws SQLException {

        // Validate customer ID and room ID
        if (customerId <= 0 || roomId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid customer ID or room ID."
            );
        }

        // Validate number of guests
        if (numberOfGuests <= 0) {
            throw new IllegalArgumentException(
                    "Number of guests must be at least 1."
            );
        }

        // Check whether customer exists
        if (!customerRepository.customerExists(customerId)) {
            throw new IllegalArgumentException(
                    "Customer not found. Please register first."
            );
        }

        // Validate dates
        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException(
                    "Check-in and check-out dates are required."
            );
        }

        if (!checkIn.isAfter(LocalDate.now().minusDays(1))) {
            throw new IllegalArgumentException(
                    "Check-in date cannot be in the past."
            );
        }

        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException(
                    "Check-out must be after check-in."
            );
        }

        // Find the selected room
        List<Room> rooms = roomRepository.getAllRooms();

        Room selectedRoom = null;

        for (Room room : rooms) {
            if (room.getRoomId() == roomId) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            throw new IllegalArgumentException(
                    "Room not found."
            );
        }

        // Check room capacity
        if (numberOfGuests > selectedRoom.getCapacity()) {
            throw new IllegalArgumentException(
                    "Room capacity exceeded! This room allows only "
                            + selectedRoom.getCapacity() + " guests."
            );
        }

        // Check room availability
        boolean available = bookingRepository.isRoomAvailable(
                roomId, checkIn, checkOut
        );

        if (!available) {
            throw new IllegalArgumentException(
                    "Sorry! This room is already booked for the selected dates."
            );
        }

        // Calculate booking amount
        long nights = ChronoUnit.DAYS.between(
                checkIn, checkOut
        );

        double totalAmount =
                nights * selectedRoom.getPricePerNight();

        // Create booking
        Booking booking = new Booking(
                0,
                customerId,
                roomId,
                checkIn,
                checkOut,
                totalAmount,
                "CONFIRMED",
                numberOfGuests
        );

        int generatedBookingId = bookingRepository.addBooking(booking);

        Booking savedBooking = new Booking(
                generatedBookingId,
                customerId,
                roomId,
                checkIn,
                checkOut,
                totalAmount,
                "CONFIRMED",
                numberOfGuests
        );

        System.out.println("Total Nights: " + nights);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Total Amount: ₹" + totalAmount);

        // Generate booking receipt
        try {
            receiptGenerator.generateReceipt(savedBooking);
        } catch (IOException e) {
            System.out.println(
                    "Booking successful, but receipt generation failed: "
                            + e.getMessage()
            );
        }
    }

    // View all bookings
    public List<Booking> getAllBookings() throws SQLException {
        return bookingRepository.getAllBookings();
    }


    // Search booking by ID
    public Booking getBookingById(int bookingId) throws SQLException {

        if (bookingId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid booking ID."
            );
        }

        Booking booking = bookingRepository.getBookingById(bookingId);

        if (booking == null) {
            throw new IllegalArgumentException(
                    "Booking not found."
            );
        }

        return booking;
    }

    // Cancel an existing booking
    public void cancelBooking(int bookingId) throws SQLException {

        if (bookingId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid booking ID."
            );
        }

        bookingRepository.cancelBooking(bookingId);
    }
}
