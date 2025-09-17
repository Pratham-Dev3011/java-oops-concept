package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Default Vehicle
        Vehicle v1 = new Vehicle();
        System.out.println(v1);

        // Parameterized Vehicle
        Vehicle v2 = new Vehicle(1, VehicleType.CAR, "Alice", VehicleStatus.AVAILABLE);
        System.out.println(v2);
    }
}