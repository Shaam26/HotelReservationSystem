
package com.hotel.util;

import com.hotel.model.Booking;

import java.io.FileWriter;
import java.io.IOException;
import java.time.temporal.ChronoUnit;

public class ReceiptGenerator {

    public void generateReceipt(Booking booking) throws IOException {

        long nights = ChronoUnit.DAYS.between(
                booking.getCheckIn(),
                booking.getCheckOut()
        );

        String fileName = "BookingReceipt_" +
                booking.getBookingId() + ".txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("====================================\n");
            writer.write("       HOTEL BOOKING RECEIPT\n");
            writer.write("====================================\n\n");

            writer.write("Booking ID      : " + booking.getBookingId() + "\n");
            writer.write("Customer ID     : " + booking.getCustomerId() + "\n");
            writer.write("Room ID         : " + booking.getRoomId() + "\n");
            writer.write("Number of Guests: " + booking.getNumberOfGuests() + "\n");
            writer.write("Check-in Date   : " + booking.getCheckIn() + "\n");
            writer.write("Check-out Date  : " + booking.getCheckOut() + "\n");
            writer.write("Total Nights    : " + nights + "\n");
            writer.write("Total Amount    : Rs. " + booking.getTotalAmount() + "\n");
            writer.write("Booking Status  : " + booking.getBookingStatus() + "\n\n");

            writer.write("====================================\n");
            writer.write("       Thank you for booking!\n");
            writer.write("====================================\n");
        }

        System.out.println("Booking receipt generated: " + fileName);
    }
}
