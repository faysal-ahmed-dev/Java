public class TestCar {

    static void main(String[] args) {
        Car ec = new ElectricCar();
        ec.start();
        ec.accelerate();
        ec.brake();

        Car fc = new FuelCar();
        fc.start();
        fc.accelerate();
        fc.brake();


    }
}
