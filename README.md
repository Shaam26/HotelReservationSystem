# Hotel Reservation System

A console-based Hotel Reservation System developed using **Java, JDBC, Maven, and MySQL**. This application helps manage hotel rooms, customer registrations, bookings, payments, and booking receipts.

## Features

### Room Management
- Add new hotel rooms.
- View all available rooms.
- Update room details.
- Delete rooms with booking-history protection.

### Customer Management
- Register new customers.
- View customer details.
- Update customer information.
- Delete customers with booking-history protection.

### Booking Management
- Create hotel room bookings.
- Search bookings by booking ID.
- View all bookings.
- Cancel bookings.
- Check room availability for selected dates.
- Validate guest capacity.
- Automatically calculate booking amounts based on the number of nights.

### Payment Management
- Process simulated payments using UPI, Card, or Cash.
- Validate payment amounts.
- Prevent duplicate successful payments.
- View payment records.

### Receipt Generation
- Automatically generate booking receipts in text format.
- Include booking ID, customer details, room details, dates, number of guests, and total amount.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 24 | Application development |
| JDBC | Database connectivity |
| MySQL | Database management |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
HotelReservationSystem/
│
├── src/
│   └── main/
│       └── java/
│           └── com/hotel/
│               ├── model/
│               ├── repository/
│               ├── service/
│               ├── util/
│               └── Main.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## Database Setup

1. Install MySQL Server and MySQL Workbench.
2. Create a database named:

```sql
CREATE DATABASE hotel_reservation;
```

3. Create the required tables:
   - rooms
   - customers
   - bookings
   - payments

4. Configure your database connection using environment variables.

## Environment Variables

Configure these variables in your IntelliJ Run Configuration:

```text
DB_URL=jdbc:mysql://localhost:3306/hotel_reservation
DB_USER=root
DB_PASSWORD=your_mysql_password
```

Replace `your_mysql_password` with your actual MySQL password.

**Never commit your real database credentials to GitHub.**

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 24 and Maven are configured.
4. Configure the MySQL database and create the required tables.
5. Add the database environment variables.
6. Wait for Maven dependencies to load.
7. Run `Main.java`.

## Application Menu

The application provides the following operations:

- Add Room
- View All Rooms
- Register Customer
- View All Customers
- Book a Room
- View All Bookings
- Cancel Booking
- Make Payment
- View All Payments
- Update Room
- Delete Room
- Update Customer
- Delete Customer
- Search Booking by ID
- Exit

## Key Concepts Demonstrated

- Object-Oriented Programming (OOP)
- JDBC database connectivity
- CRUD operations
- PreparedStatement and SQL queries
- Exception handling
- Input validation
- Service and Repository architecture
- Database relationships and foreign keys
- Date handling using Java Time API

## Future Enhancements

- Graphical user interface.
- Online payment gateway integration.
- User authentication and authorization.
- Booking history and reporting dashboard.

---

**Project:** Hotel Reservation System  
**Language:** Java  
**Database:** MySQL  
**Development Tool:** IntelliJ IDEA
