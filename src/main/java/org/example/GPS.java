package org.example;
public class GPS {
    public GPS() {
        System.out.println("GPS Activated");
    }

    public void navigate() {
        System.out.println("GPS Navigation Started");
    }

    @Override
    public String toString() {
        return "GPS{enabled=true}";
    }
}