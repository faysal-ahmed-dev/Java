public class AverageOfArray {
    public static void main(String[] args){
        int[] arr = ArrayUtility.inputArray();

        float sum = 0;
        for(int i=0; i< arr.length; i++){
            sum += arr[i];
        }
        System.out.printf("You entered: ");
        for(int i=0; i< arr.length; i++){
            System.out.printf(arr[i] + ", ");
        }

        System.out.println("\nSum = " + sum);
        float average = sum / arr.length;
        System.out.printf("Average = " + average);
    }
}
