
package com.hotel.service;

import com.hotel.model.Room;
import com.hotel.repository.RoomRepository;

import java.sql.SQLException;
import java.util.List;

public class RoomService {

    private final RoomRepository roomRepository =
            new RoomRepository();

    // Add room after validating details
    public void addRoom(Room room) throws SQLException {

        if (room.getRoomNumber() <= 0) {
            throw new IllegalArgumentException(
                    "Room number must be positive."
            );
        }

        if (room.getCategory() == null ||
                room.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Room category cannot be empty."
            );
        }

        if (room.getPricePerNight() <= 0) {
            throw new IllegalArgumentException(
                    "Room price must be positive."
            );
        }

        if (room.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Room capacity must be positive."
            );
        }

        roomRepository.addRoom(room);
    }

    // Get all rooms
    public List<Room> getAllRooms() throws SQLException {
        return roomRepository.getAllRooms();
    }

    // Update room after validating details
    public void updateRoom(Room room) throws SQLException {

        if (room.getRoomId() <= 0) {
            throw new IllegalArgumentException(
                    "Invalid room ID."
            );
        }

        if (room.getRoomNumber() <= 0) {
            throw new IllegalArgumentException(
                    "Room number must be positive."
            );
        }

        if (room.getCategory() == null ||
                room.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Room category cannot be empty."
            );
        }

        if (room.getPricePerNight() <= 0) {
            throw new IllegalArgumentException(
                    "Room price must be positive."
            );
        }

        if (room.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Room capacity must be positive."
            );
        }

        roomRepository.updateRoom(room);
    }

    // Delete room after checking booking records
    public void deleteRoom(int roomId) throws SQLException {

        if (roomId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid room ID."
            );
        }

        // Check whether the room exists
        boolean roomExists = false;

        List<Room> rooms = roomRepository.getAllRooms();

        for (Room room : rooms) {
            if (room.getRoomId() == roomId) {
                roomExists = true;
                break;
            }
        }

        if (!roomExists) {
            throw new IllegalArgumentException(
                    "Room not found."
            );
        }

        // Prevent deletion if bookings exist
        if (roomRepository.hasBookings(roomId)) {
            throw new IllegalArgumentException(
                    "Cannot delete this room because booking records exist."
            );
        }

        roomRepository.deleteRoom(roomId);
    }

}
