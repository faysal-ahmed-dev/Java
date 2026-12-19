import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter number to check: ");
        int num = input.nextInt();
        int copy = num;

        int reverse = 0;
        int i = 0;
        while(num > 0){
            int digit = num % 10;
            reverse = (reverse * 10) + digit;

            num/= 10;
        }

        if(copy == reverse){
            System.out.println(copy + " is Palindrome");
        }else {
            System.out.println(copy + " is Not Palindrome");
        }
    }
}
