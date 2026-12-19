import java.util.Scanner;

public class AdditionFunction{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = input.nextInt();
        System.out.print("Enter second Number: ");
        int y = input.nextInt();

        int sum = addition(x, y);
        System.out.println(sum);

    }

    public static int addition(int x, int y){
        int sum;
        sum = x+y;
        return sum;
    }
}