public class Car {
    //instance variables
    int numOfWheels;
    int numOfSeats;
    String color;
    double currentFuelLt;
    float maxSpeed;

    //instance methods
    public void drive(){
        if(currentFuelLt <=0){
            System.out.println("Car is out of Fuel");
        }else {
            System.out.println("Car is driving");
            currentFuelLt--;
        }
    }

    public void addFuel(double fuel){
        currentFuelLt += fuel;
    }

    public double getCurrentFuelLt(){
        return currentFuelLt;
    }

    public float getMaxSpeed(){
        return maxSpeed;
    }
}
