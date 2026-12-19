import java.util.Scanner;

public class ProductOfArray {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter number of elements: ");
        int n = input.nextInt();
        
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            System.out.printf("Enter element ->" + (i+1) + ": ");
            arr[i] = input.nextInt();
        }

        int result = 1;

        for (int i=0; i<n; i++){
            result *= arr[i];
        }
        System.out.println(result);
        
    }
}
