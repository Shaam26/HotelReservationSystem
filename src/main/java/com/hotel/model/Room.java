
package com.hotel.model;

public class Room {

    private int roomId;
    private int roomNumber;
    private String category;
    private double pricePerNight;
    private int capacity;

    public Room(int roomId, int roomNumber, String category,
                double pricePerNight, int capacity) {

        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.capacity = capacity;
    }

    public int getRoomId() {
        return roomId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getCapacity() {
        return capacity;
    }

    public void displayRoomDetails() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price Per Night: ₹" + pricePerNight);
        System.out.println("Capacity: " + capacity);
    }
}
