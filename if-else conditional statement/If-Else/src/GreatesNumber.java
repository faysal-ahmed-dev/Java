import java.util.Scanner;

public class GreatesNumber {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter first number: ");
        int a = input.nextInt();

        System.out.printf("Enter second number: ");
        int b = input.nextInt();

        System.out.printf("Enter third number: ");
        int c = input.nextInt();

        if(a >= b && a >= c){
            System.out.println(a + " is the greatest");
        }
        else if(b >= a && b >= c){
            System.out.println(b + " is the greatest");
        }
        else {
            System.out.println(c + " is the greatest");
        }
    }
}
