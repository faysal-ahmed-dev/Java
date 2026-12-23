import java.util.Scanner;

public class RandomMethod {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.printf("Enter How many random numbers you want: ");
        int n = input.nextInt();
        System.out.printf("Enter starting point: ");
        int st = input.nextInt();
        System.out.printf("Enter ending point: ");
        int end = input.nextInt();

        int count = 0;

        do {
            double random = Math.random()*end;
            if(random >= st && random <= end){
            System.out.println(Math.round(random));

            count++;
            }
        } while(count != n);

    }
}
