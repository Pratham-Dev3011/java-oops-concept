package org.example;

import java.util.Optional;

enum VehicleType {
    CAR, BIKE
}

// Enum for Vehicle Status
enum VehicleStatus {
    AVAILABLE, BOOKED
}

// Vehicle Class
sealed class Vehicle permits Car, Bike {
    private int id;
    private VehicleType type;
    private String owner;
    private VehicleStatus status;
    private Optional<String> promoCode;
    public static int vehicleCount = 0;



    // Default Constructor
    public Vehicle() {
        this.id = 0;
        this.type = null;
        this.owner = "Unknown";
        this.status = VehicleStatus.AVAILABLE;
        this.promoCode=Optional.empty();
        vehicleCount++;
    }

    // Parameterized Constructor
    public Vehicle(int id, VehicleType type, String owner, VehicleStatus status) {
        this.id = id;
        this.type = type;
        this.owner = owner;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public VehicleType getType() { return type; }
    public void setType(VehicleType type) { this.type = type; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public VehicleStatus getStatus() { return status; }
    public void setStatus(VehicleStatus status) { this.status = status; }

    public int getvehiclesount(){
        return vehicleCount;
    }

    // toString Method
    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", type=" + type +
                ", owner='" + owner + '\'' +
                ", status=" + status +
                '}';
    }
}