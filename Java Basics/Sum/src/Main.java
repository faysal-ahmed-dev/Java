import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a;
        int b;
        int sum;

        System.out.print("Enter First Integer: ");
        Scanner input = new Scanner(System.in);
        a = input.nextInt();
        System.out.print("Enter Second Integer: ");
        b = input.nextInt();

        sum = a + b;
        System.out.println("Sum is: " + sum);
    }
}