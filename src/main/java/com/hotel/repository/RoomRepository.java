
package com.hotel.repository;

import com.hotel.model.Room;
import com.hotel.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoomRepository {

    // Insert a room into MySQL
    public void addRoom(Room room) throws SQLException {

        String sql = "INSERT INTO rooms " +
                "(room_number, category, price_per_night, capacity) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, room.getRoomNumber());
            statement.setString(2, room.getCategory());
            statement.setDouble(3, room.getPricePerNight());
            statement.setInt(4, room.getCapacity());

            statement.executeUpdate();

            System.out.println("Room added successfully!");
        }
    }

    // Retrieve all rooms from MySQL
    public List<Room> getAllRooms() throws SQLException {

        List<Room> rooms = new ArrayList<>();

        String sql = "SELECT * FROM rooms";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Room room = new Room(
                        resultSet.getInt("room_id"),
                        resultSet.getInt("room_number"),
                        resultSet.getString("category"),
                        resultSet.getDouble("price_per_night"),
                        resultSet.getInt("capacity")
                );

                rooms.add(room);
            }
        }

        return rooms;
    }

    // Update an existing room
    public void updateRoom(Room room) throws SQLException {

        String sql = "UPDATE rooms SET " +
                "room_number = ?, " +
                "category = ?, " +
                "price_per_night = ?, " +
                "capacity = ? " +
                "WHERE room_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, room.getRoomNumber());
            statement.setString(2, room.getCategory());
            statement.setDouble(3, room.getPricePerNight());
            statement.setInt(4, room.getCapacity());
            statement.setInt(5, room.getRoomId());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Room updated successfully!");
            } else {
                System.out.println("Room not found.");
            }
        }
    }

    // Check whether a room has booking records
    public boolean hasBookings(int roomId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM bookings WHERE room_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, roomId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // Delete a room
    public void deleteRoom(int roomId) throws SQLException {

        String sql = "DELETE FROM rooms WHERE room_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, roomId);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Room deleted successfully!");
            } else {
                System.out.println("Room not found.");
            }
        }
    }

}
