package org.example;

final class Bike extends Vehicle implements Bookable, vehicalAction {
    public Bike(int id, String owner) {
        super(id, VehicleType.BIKE, owner, VehicleStatus.AVAILABLE); vehicleCount++;
    }

    public void helmetRequired() {
        System.out.println("Helmet is mandatory for Bike owned by ");
    }

    @Override
    public void book() {
        setStatus(VehicleStatus.BOOKED);
        System.out.println("Bike booked successfully for " + getOwner());
    }
    @Override
    public void preform() {
        System.out.println("Bike is performing an action.");
    }
}