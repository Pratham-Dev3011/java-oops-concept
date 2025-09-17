package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
            Car car = new Car(2, "Bob");
            car.airCondition();
            car.book();
            System.out.println(car);

            Bike bike = new Bike(3, "Alice");
            bike.helmetRequired();
            bike.book();
            System.out.println(bike);
        }
    }