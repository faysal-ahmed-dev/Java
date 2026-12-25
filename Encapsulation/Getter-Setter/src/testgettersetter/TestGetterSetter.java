package testgettersetter;

import gettersetter.Car;

public class TestGetterSetter {

    public static void main(String[] args) {
        Car car = new Car("Blue", "m5", 250, 34.5, 50000);

        System.out.println(car.getColor());
        System.out.println(car.getModel());
        System.out.println(car.topspeed);

        car.setColor("Yellow");
        System.out.println(car.getColor());
    }
}
