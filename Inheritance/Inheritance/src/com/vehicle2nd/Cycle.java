package com.vehicle2nd;

import com.vehicle.TwoWheeler;

public class Cycle extends TwoWheeler {

    Cycle(){
        this.passenger = 1;
    }
    static void main(String[] args) {

        Cycle cycle = new Cycle();
        System.out.printf("Wheel = %d\n",cycle.wheel);
        cycle.drive();
        System.out.printf("Passenger = %d\n",cycle.passenger);
    }
}
