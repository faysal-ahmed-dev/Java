import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Enter Your Name: ");
        Scanner input = new Scanner(System.in);

        String name = input.nextLine();
        System.out.print("Hello " + name+ ". Tell me your age: ");
        int age = input.nextInt();
        System.out.println(name + " Your age is "+age);
    }
}