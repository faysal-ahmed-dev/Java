package pkg.cardetails;

public class Car {
    int numOfWheels;
    int numOfSeats;
    String color;
    double currentFuelLt;
    double maxSpeed;

    public Car(int numOfWheels, int numOfSeats, String color, double currentFuelLt, double maxSpeed) {
        this.numOfWheels = numOfWheels;
        this.numOfSeats = numOfSeats;
        this.color = color;
        this.currentFuelLt = currentFuelLt;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Car{");
        sb.append("numOfWheels=").append(numOfWheels);
        sb.append(", numOfSeats=").append(numOfSeats);
        sb.append(", color='").append(color).append('\'');
        sb.append(", currentFuelLt=").append(currentFuelLt);
        sb.append(", maxSpeed=").append(maxSpeed);
        sb.append('}');
        return sb.toString();
    }
}
