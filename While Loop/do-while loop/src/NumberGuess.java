import java.util.Scanner;

public class NumberGuess {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int value = 5;
        int num;

        do{
            System.out.printf("Enter Number: ");
            num = input.nextInt();

            if(num == value){
                System.out.println("You Guess Right = " + value);
            }

        }while (num != value);
    }
}