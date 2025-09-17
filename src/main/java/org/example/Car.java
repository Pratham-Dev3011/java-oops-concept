package org.example;

final class Car extends Vehicle implements Bookable{
    private GPS gps;
    public Car(int id, String owner) {

        super(id, VehicleType.CAR, owner, VehicleStatus.AVAILABLE);
        this.gps = new GPS();
        vehicleCount++;
    }
    public void airCondition() {
        System.out.println("yes all cars have ac");
    }
    public void allWheelDrive() {
        System.out.println("yes all cars have 4wd");
    }
    public void starttrip(){
        this.gps.navigate();
    }




    @Override
    public void book() {

    }
}
