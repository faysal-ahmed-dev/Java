package gettersetter;

public class Car {
    private String color;
    private String model;
    public int topspeed;
    private double fuelLevel;
    private int price;

    public Car(String color, String model, int topspeed, double fuelLevel, int price) {
        this.color = color;
        this.model = model;
        this.topspeed = topspeed;
        this.fuelLevel = fuelLevel;
        this.price = price;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        if(color.equalsIgnoreCase("Yellow")){
            System.out.println("Yellow is not good, set another");
        }else {
            this.color = color;
        }
    }

    public String getModel(){
        return model;
    }
}
