package org.example;

public class Car extends Vehicle implements Bookable{
    public Car(int id, String owner) {
        super(id, VehicleType.CAR, owner, VehicleStatus.AVAILABLE);
    }
    public void airCondition() {
        System.out.println("yes all cars have ac");
    }
    public void allWheelDrive() {
        System.out.println("yes all cars have 4wd");
    }




    @Override
    public void book() {

    }
}
