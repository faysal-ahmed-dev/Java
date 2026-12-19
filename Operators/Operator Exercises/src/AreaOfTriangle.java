import java.util.Scanner;

public class AreaOfTriangle {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of the triange: ");
        int b = input.nextInt();
        System.out.print("Enter height of the triange: ");
        int h = input.nextInt();

        double area = 0.5*b*h;

        System.out.println("Area of the triange is = " + area);

    }
}
