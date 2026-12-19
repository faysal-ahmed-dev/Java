// 75% discount for age<5; 50% for female; 25% for age>65;

import java.util.Scanner;

public class Discount {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Age: ");
        int age = input.nextInt();

        System.out.print("Are you a Female (true/false): ");
        boolean isFemale = input.nextBoolean();

        if(age<5) {
            System.out.println("You got 75% discount");
        }
        else if(isFemale){
            System.out.println("You got 50% discount");
        }
        else if(age>65 && !isFemale){
            System.out.println("You got 25% discount");
        }
        else{
            System.out.println("No Discount");
        }
    }
}
