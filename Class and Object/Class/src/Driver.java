public class Driver {
    static void main(String[] args) {
        Car myCar = new Car();
        myCar.drive();
        myCar.drive();
        myCar.addFuel(6.5);
        myCar.drive();
        myCar.drive();
        myCar.addFuel(2.5);
        double fuelLevel = myCar.getCurrentFuelLt();
        System.out.printf("Fuel = " + fuelLevel);
    }
}
