package org.example;

class Bike extends Vehicle implements Bookable {
    public Bike(int id, String owner) {
        super(id, VehicleType.BIKE, owner, VehicleStatus.AVAILABLE);
    }

    public void helmetRequired() {
        System.out.println("Helmet is mandatory for Bike owned by ");
    }

    @Override
    public void book() {
        setStatus(VehicleStatus.BOOKED);
        System.out.println("Bike booked successfully for " + getOwner());
    }
}