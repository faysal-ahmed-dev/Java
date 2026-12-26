package com.vehicle;

public class Bike extends TwoWheeler{
    int numOfBrakes = 2;

    static void main(String[] args) {
        Bike bike = new Bike();

        System.out.printf("Wheel = %d\n",bike.wheel);
        bike.drive();
        System.out.printf("Passenger = %d\n",bike.passenger);
        System.out.printf("Number of brakes = %d\n", bike.numOfBrakes);

    }
}
