
package com.hotel.model;

public class Payment {

    private int paymentId;
    private int bookingId;
    private String paymentMethod;
    private double amount;
    private String paymentStatus;

    public Payment(int paymentId, int bookingId,
                   String paymentMethod, double amount,
                   String paymentStatus) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void displayPaymentDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Amount: ₹" + amount);
        System.out.println("Payment Status: " + paymentStatus);
    }
}
