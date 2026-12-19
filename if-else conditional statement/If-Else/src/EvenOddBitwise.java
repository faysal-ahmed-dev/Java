import java.util.Scanner;

public class EvenOddBitwise {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter Number: ");
        int num = input.nextInt();

        if((num & 1) == 1){
            System.out.println("Odd Number");
        } else {
            System.out.println("Even Number");
        }
    }
}
