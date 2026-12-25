//77. Calculate the area and circumference of a circle for a given radius
//using Math.PI and Class

import java.util.Scanner;

public class Circle {
    int radius;

    Circle(int radius){
        this.radius = radius;
    }
    public double area(){
        return Math.PI * Math.pow(radius, 2);
    }

    public double circumference(){
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle{ \nradius: " +radius+ ", " +
                "\narea: " +area()+ ", \ncircumference: "+circumference()+ "\n}";
    }

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.printf("Enter radius of circle: ");
        int rad = input.nextInt();

        Circle circle = new Circle(rad);

        System.out.println(circle.area());
        System.out.println(circle.circumference());
        System.out.println(circle);
    }
}
