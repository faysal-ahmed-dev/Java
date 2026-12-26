package com.vehicle;

public class TwoWheeler extends Vehicle{
    public TwoWheeler(){
        this.wheel = 2;
        this.passenger = 2;
    }

    static void main(String[] args) {
        TwoWheeler twoWheeler = new TwoWheeler();

        System.out.printf("Wheel = %d\n",twoWheeler.wheel);
        twoWheeler.drive();
        System.out.printf("Passenger = %d\n",twoWheeler.passenger);
    }
}
