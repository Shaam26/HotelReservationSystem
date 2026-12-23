
package com.hotel.service;

import com.hotel.model.Payment;
import com.hotel.repository.PaymentRepository;

import java.sql.SQLException;
import java.util.List;

public class PaymentService {

    private final PaymentRepository paymentRepository =
            new PaymentRepository();

    // Process a simulated payment
    public void processPayment(Payment payment)
            throws SQLException {

        // Validate booking ID
        if (payment.getBookingId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid booking ID."
            );
        }

        // Validate payment amount
        if (payment.getAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive."
            );
        }

        // Validate payment method
        if (payment.getPaymentMethod() == null ||
                payment.getPaymentMethod().isBlank()) {
            throw new IllegalArgumentException(
                    "Payment method is required."
            );
        }

        String method = payment.getPaymentMethod().trim().toUpperCase();

        if (!method.equals("UPI") &&
                !method.equals("CARD") &&
                !method.equals("CASH")) {
            throw new IllegalArgumentException(
                    "Invalid payment method. Choose UPI, CARD, or CASH."
            );
        }
        // Check whether booking exists
        if (!paymentRepository.bookingExists(
                payment.getBookingId())) {

            throw new IllegalArgumentException(
                    "Booking not found."
            );
        }

        // Check whether booking is confirmed
        if (!paymentRepository.isBookingConfirmed(
                payment.getBookingId())) {

            throw new IllegalArgumentException(
                    "Payment cannot be processed. Booking is cancelled."
            );
        }

        // Prevent duplicate payments
        if (paymentRepository.paymentExists(
                payment.getBookingId())) {

            throw new IllegalArgumentException(
                    "Payment already completed for this booking."
            );
        }

        // Get actual booking amount
        double bookingAmount =
                paymentRepository.getBookingAmount(
                        payment.getBookingId()
                );

        // Check payment amount
        if (Math.abs(payment.getAmount() - bookingAmount) > 0.001) {
            throw new IllegalArgumentException(
                    "Payment amount does not match booking amount. Expected: ₹"
                            + bookingAmount
            );
        }

        // Simulate successful payment
        Payment successfulPayment = new Payment(
                0,
                payment.getBookingId(),
                payment.getPaymentMethod(),
                payment.getAmount(),
                "SUCCESS"
        );

        paymentRepository.addPayment(successfulPayment);
    }

    // View all payments
    public List<Payment> getAllPayments() throws SQLException {
        return paymentRepository.getAllPayments();
    }
}
