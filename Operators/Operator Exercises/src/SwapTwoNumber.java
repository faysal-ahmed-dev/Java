import java.util.Scanner;

public class SwapTwoNumber {
    public static void main() {
        Scanner input = new Scanner(System.in);
        int temp;
        int a;
        System.out.print("Enter value of a : ");
        a = input.nextInt();

        int b;
        System.out.print("Enter value of b : ");
        b = input.nextInt();

        temp = a;
        a = b;
        b = temp;

        System.out.printf("a = "+ a + "\nb = "+ b);
    }
}