
package com.hotel.repository;

import com.hotel.model.Booking;
import com.hotel.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookingRepository {

    // Save a new booking and return generated booking ID
    public int addBooking(Booking booking) throws SQLException {

        String sql = "INSERT INTO bookings " +
                "(customer_id, room_id, check_in, check_out, total_amount, booking_status, number_of_guests) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, booking.getCustomerId());
            statement.setInt(2, booking.getRoomId());
            statement.setDate(3, java.sql.Date.valueOf(booking.getCheckIn()));
            statement.setDate(4, java.sql.Date.valueOf(booking.getCheckOut()));
            statement.setDouble(5, booking.getTotalAmount());
            statement.setString(6, booking.getBookingStatus());
            statement.setInt(7, booking.getNumberOfGuests());

            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {
                    int bookingId = generatedKeys.getInt(1);

                    System.out.println("Booking created successfully!");

                    return bookingId;
                } else {
                    throw new SQLException(
                            "Creating booking failed. No ID was generated."
                    );
                }
            }
        }
    }

    // Retrieve all bookings
    public List<Booking> getAllBookings() throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM bookings";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Booking booking = new Booking(
                        resultSet.getInt("booking_id"),
                        resultSet.getInt("customer_id"),
                        resultSet.getInt("room_id"),
                        resultSet.getDate("check_in").toLocalDate(),
                        resultSet.getDate("check_out").toLocalDate(),
                        resultSet.getDouble("total_amount"),
                        resultSet.getString("booking_status"),
                        resultSet.getInt("number_of_guests")
                );

                bookings.add(booking);
            }
        }

        return bookings;
    }

    // Retrieve a booking using booking ID
    public Booking getBookingById(int bookingId) throws SQLException {

        String sql = "SELECT * FROM bookings WHERE booking_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Booking(
                            resultSet.getInt("booking_id"),
                            resultSet.getInt("customer_id"),
                            resultSet.getInt("room_id"),
                            resultSet.getDate("check_in").toLocalDate(),
                            resultSet.getDate("check_out").toLocalDate(),
                            resultSet.getDouble("total_amount"),
                            resultSet.getString("booking_status"),
                            resultSet.getInt("number_of_guests")
                    );
                }
            }
        }

        return null;
    }


    // Check room availability
    public boolean isRoomAvailable(int roomId,
                                   java.time.LocalDate checkIn,
                                   java.time.LocalDate checkOut)
            throws SQLException {

        String sql = "SELECT COUNT(*) FROM bookings " +
                "WHERE room_id = ? " +
                "AND booking_status = 'CONFIRMED' " +
                "AND check_in < ? " +
                "AND check_out > ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, roomId);
            statement.setDate(2, java.sql.Date.valueOf(checkOut));
            statement.setDate(3, java.sql.Date.valueOf(checkIn));

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1) == 0;
                }
            }
        }

        return false;
    }

    // Cancel a booking
    public void cancelBooking(int bookingId) throws SQLException {

        String sql = "UPDATE bookings " +
                "SET booking_status = 'CANCELLED' " +
                "WHERE booking_id = ? " +
                "AND booking_status = 'CONFIRMED'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Booking cancelled successfully!");
            } else {
                System.out.println(
                        "Booking not found or already cancelled."
                );
            }
        }
    }
}
