
package com.hotel;

import com.hotel.model.*;
import com.hotel.service.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RoomService roomService = new RoomService();
        CustomerService customerService = new CustomerService();
        BookingService bookingService = new BookingService();
        PaymentService paymentService = new PaymentService();

        while (true) {

            System.out.println("\n================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Register Customer");
            System.out.println("4. View All Customers");
            System.out.println("5. Book a Room");
            System.out.println("6. View All Bookings");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Make Payment");
            System.out.println("9. View All Payments");
            System.out.println("10. Update Room");
            System.out.println("11. Delete Room");
            System.out.println("12. Update Customer");
            System.out.println("13. Delete Customer");
            System.out.println("14. Search Booking by ID");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter room number: ");
                        int roomNumber = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter price per night: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter capacity: ");
                        int capacity = Integer.parseInt(sc.nextLine());

                        Room room = new Room(
                                0, roomNumber, category, price, capacity
                        );

                        roomService.addRoom(room);
                        break;

                    case 2:
                        List<Room> rooms = roomService.getAllRooms();

                        System.out.println("\n===== ROOM RECORDS =====");

                        for (Room r : rooms) {
                            r.displayRoomDetails();
                            System.out.println("----------------------");
                        }
                        break;

                    case 3:
                        System.out.print("Enter customer name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter phone: ");
                        String phone = sc.nextLine();

                        Customer customer = new Customer(
                                0, name, email, phone
                        );

                        customerService.registerCustomer(customer);
                        break;

                    case 4:
                        List<Customer> customers =
                                customerService.getAllCustomers();

                        System.out.println("\n===== CUSTOMER RECORDS =====");

                        for (Customer c : customers) {
                            c.displayCustomerDetails();
                            System.out.println("----------------------");
                        }
                        break;


                    case 5:
                        System.out.print("Enter customer ID: ");
                        int customerId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter room ID: ");
                        int roomId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter number of guests: ");
                        int numberOfGuests = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter check-in date (YYYY-MM-DD): ");
                        LocalDate checkIn = LocalDate.parse(sc.nextLine());

                        System.out.print("Enter check-out date (YYYY-MM-DD): ");
                        LocalDate checkOut = LocalDate.parse(sc.nextLine());

                        bookingService.createBooking(
                                customerId,
                                roomId,
                                checkIn,
                                checkOut,
                                numberOfGuests
                        );
                        break;


                    case 6:
                        List<Booking> bookings =
                                bookingService.getAllBookings();

                        System.out.println("\n===== BOOKING RECORDS =====");

                        for (Booking b : bookings) {
                            b.displayBookingDetails();
                            System.out.println("----------------------");
                        }
                        break;

                    case 7:
                        System.out.print("Enter booking ID to cancel: ");
                        int bookingId = Integer.parseInt(sc.nextLine());

                        bookingService.cancelBooking(bookingId);
                        break;

                    case 8:
                        System.out.print("Enter booking ID: ");
                        int paymentBookingId =
                                Integer.parseInt(sc.nextLine());

                        System.out.print("Enter payment method (UPI/CARD/CASH): ");
                        String method = sc.nextLine();

                        System.out.print("Enter amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        Payment payment = new Payment(
                                0,
                                paymentBookingId,
                                method,
                                amount,
                                "SUCCESS"
                        );

                        paymentService.processPayment(payment);
                        break;

                    case 9:
                        List<Payment> payments =
                                paymentService.getAllPayments();

                        System.out.println("\n===== PAYMENT RECORDS =====");

                        for (Payment p : payments) {
                            p.displayPaymentDetails();
                            System.out.println("----------------------");
                        }
                        break;


                    case 10:
                        System.out.print("Enter room ID to update: ");
                        int updateRoomId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter new room number: ");
                        int newRoomNumber = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter new category: ");
                        String newCategory = sc.nextLine();

                        System.out.print("Enter new price per night: ");
                        double newPrice = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter new capacity: ");
                        int newCapacity = Integer.parseInt(sc.nextLine());

                        Room updatedRoom = new Room(
                                updateRoomId,
                                newRoomNumber,
                                newCategory,
                                newPrice,
                                newCapacity
                        );

                        roomService.updateRoom(updatedRoom);
                        break;


                    case 11:
                        System.out.print("Enter room ID to delete: ");
                        int deleteRoomId = Integer.parseInt(sc.nextLine());

                        roomService.deleteRoom(deleteRoomId);
                        break;


                    case 12:
                        System.out.print("Enter customer ID to update: ");
                        int updateCustomerId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter new customer name: ");
                        String newCustomerName = sc.nextLine();

                        System.out.print("Enter new email: ");
                        String newCustomerEmail = sc.nextLine();

                        System.out.print("Enter new phone number: ");
                        String newCustomerPhone = sc.nextLine();

                        Customer updatedCustomer = new Customer(
                                updateCustomerId,
                                newCustomerName,
                                newCustomerEmail,
                                newCustomerPhone
                        );

                        customerService.updateCustomer(updatedCustomer);
                        break;


                    case 13:
                        System.out.print("Enter customer ID to delete: ");
                        int deleteCustomerId = Integer.parseInt(sc.nextLine());

                        customerService.deleteCustomer(deleteCustomerId);
                        break;


                    case 14:
                        System.out.print("Enter booking ID to search: ");
                        int searchBookingId = Integer.parseInt(sc.nextLine());

                        Booking foundBooking = bookingService.getBookingById(searchBookingId);
                        foundBooking.displayBookingDetails();
                        break;

                    case 0:
                        System.out.println(
                                "Thank you for using Hotel Reservation System!"
                        );
                        sc.close();
                        return;

                    default:
                        System.out.println(
                                "Invalid choice! Please enter a number between 0 and 14."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input! Please enter a valid number."
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date! Please use YYYY-MM-DD format."
                );

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (SQLException e) {

                System.out.println(
                        "Database error: Unable to complete the operation."
                );

            } catch (Exception e) {

                System.out.println(
                        "Unexpected error: " + e.getMessage()
                );
            }
        }
    }
}
