import java.util.Scanner;

public class GCD {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter first number: ");
        int a = input.nextInt();

        System.out.printf("Enter first number: ");
        int b = input.nextInt();

        int min;
        if(a > b){
            min = a;
        }else {
            min = b;
        }

        int gcd = 1;
        int i = 2;
        while(i <= min){
            if(a % i == 0 && b % i == 0){
                gcd = i;
            }
            i++;
        }

        System.out.println("GCD = " + gcd);
    }
}
