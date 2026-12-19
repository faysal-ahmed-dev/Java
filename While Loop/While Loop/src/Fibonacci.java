
//Create a program to print the Fibonacci series up to a certain number.
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter number where to ptint: ");
        int num = input.nextInt();

        if(num < 0){
            System.out.println("Value must be greater than or equal to 0");
            return;
        }

        int a = 0, b = 0, c = 1;
        System.out.printf("0 ");

        while(c <= num){
            System.out.printf(c + " ");
            a = b;
            b = c;
            c = a + b;
        }
    }
}
