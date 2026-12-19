import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray(){
        Scanner input = new Scanner(System.in);

        System.out.printf("Enter Number of Elements: ");
        int n = input.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            System.out.printf("Enter element-> " + (i+1) + ": ");
            arr[i] = input.nextInt();
        }

        return arr;
    }

    static void main(String[] args) {
        int[] newArr = inputArray();

        for(int i=0; i< newArr.length; i++){
            System.out.printf(newArr[i] + " ");
        }
    }
}
