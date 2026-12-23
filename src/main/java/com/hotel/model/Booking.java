
package com.hotel.model;

import java.time.LocalDate;

public class Booking {

    private int bookingId;
    private int customerId;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalAmount;
    private String bookingStatus;
    private int numberOfGuests;

    public Booking(int bookingId, int customerId, int roomId,
                   LocalDate checkIn, LocalDate checkOut,
                   double totalAmount, String bookingStatus,
                   int numberOfGuests) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.numberOfGuests = numberOfGuests;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getRoomId() {
        return roomId;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public void displayBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Room ID: " + roomId);
        System.out.println("Check-in: " + checkIn);
        System.out.println("Check-out: " + checkOut);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Status: " + bookingStatus);
    }
}
