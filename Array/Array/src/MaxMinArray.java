public class MaxMinArray {
    static void main(String[] args) {
        int[] arr = ArrayUtility.inputArray();

        int max = max(arr);
        int min = min(arr);

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
    }

    public static int max(int[] arr){
        if(arr.length == 0){

            return Integer.MAX_VALUE;
        }

        int max = arr[0];
        for (int i=0; i<arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }

        return max;
    }

    public static int min(int[] arr){
        if(arr.length == 0){

            return Integer.MIN_VALUE;
        }

        int min = arr[0];
        for (int i=0; i<arr.length; i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }

        return min;
    }
}
