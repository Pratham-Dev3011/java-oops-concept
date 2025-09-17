package org.example;

import java.util.*;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles=new ArrayList<>();
        ArrayList<Bike> bikes=new ArrayList<>();
        ArrayList<Car> cars=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while(true) {

            System.out.println("1. Add Bike\n2. Add Car\n3. show bikes\n4. show cars\n5. show all vehicles\n6. Exit");
            System.out.println("Enter your choice:");
            int choice = new java.util.Scanner(System.in).nextInt();
            if (choice == 1) {
                System.out.println("Enter Bike ID and Owner Name:");
                int id = sc.nextInt();
                String owner = sc.next();
                bikes.add(new Bike(id, owner));
                System.out.println("bike added");
                vehicles.add(new Bike(id, owner));
            } else if (choice == 2) {
                System.out.println("Enter Car ID and Owner Name:");
                int id = sc.nextInt();
                String owner = sc.next();
                cars.add(new Car(id, owner));
                System.out.println("car added");
                vehicles.add(new Car(id, owner));
            } else if (choice == 3) {
                System.out.println("Bikes:");
                for (Bike b : bikes) {
                    System.out.println(b);
                }
            } else if (choice == 4) {
                System.out.println("Cars:");
                for (Car c : cars) {
                    System.out.println(c);
                }
            } else if (choice == 5) {
                System.out.println("All Vehicles:");
                for (Vehicle v : vehicles) {
                    System.out.println(v);
                }
            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
