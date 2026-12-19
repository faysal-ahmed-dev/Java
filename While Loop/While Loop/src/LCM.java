import java.util.Scanner;

public class LCM{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter first number: ");
        int a = input.nextInt();

        System.out.printf("Enter first number: ");
        int b = input.nextInt();

        int i = 1;
        while(i <= b){
            int factor = a * i;
            if(factor % b == 0){
                System.out.println("LCM of " + a + " and " + b + " = " + factor);
                break;
            }
            i++;
        }
    }
}