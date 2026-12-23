
package com.hotel.repository;

import com.hotel.model.Payment;
import com.hotel.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    // Save payment details
    public void addPayment(Payment payment) throws SQLException {

        String sql = "INSERT INTO payments " +
                "(booking_id, payment_method, amount, payment_status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getBookingId());
            statement.setString(2, payment.getPaymentMethod());
            statement.setDouble(3, payment.getAmount());
            statement.setString(4, payment.getPaymentStatus());

            statement.executeUpdate();

            System.out.println("Payment recorded successfully!");
        }
    }

    // Check whether booking exists
    public boolean bookingExists(int bookingId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM bookings WHERE booking_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // Check whether booking is confirmed
    public boolean isBookingConfirmed(int bookingId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM bookings " +
                "WHERE booking_id = ? AND booking_status = 'CONFIRMED'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // Retrieve booking amount
    public double getBookingAmount(int bookingId) throws SQLException {

        String sql = "SELECT total_amount FROM bookings WHERE booking_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getDouble("total_amount");
                }
            }
        }

        return -1;
    }

    // Retrieve all payments
    public List<Payment> getAllPayments() throws SQLException {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM payments";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Payment payment = new Payment(
                        resultSet.getInt("payment_id"),
                        resultSet.getInt("booking_id"),
                        resultSet.getString("payment_method"),
                        resultSet.getDouble("amount"),
                        resultSet.getString("payment_status")
                );

                payments.add(payment);
            }
        }

        return payments;
    }

    // Check whether a successful payment already exists
    public boolean paymentExists(int bookingId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM payments " +
                "WHERE booking_id = ? AND payment_status = 'SUCCESS'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, bookingId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }

}
