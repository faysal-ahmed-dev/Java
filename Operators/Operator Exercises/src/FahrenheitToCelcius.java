import java.util.Scanner;

public class FahrenheitToCelcius {
   public static void main() {
       Scanner input = new Scanner(System.in);
       System.out.print("Enter Fahrenheit: ");
       double F = input.nextDouble();

       double C = (F-32) * 5/9;

       System.out.println(F+"F = " + C +"C");
    }
}