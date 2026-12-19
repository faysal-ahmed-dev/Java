public class TwoDimentionalArray{
    static void main(String[] args) {

        int[][] arr2d = {{1,3}, {4,5,6}, {7,8,9}};

        for(int i=0; i< arr2d.length; i++){
            for(int j=0; j<arr2d[i].length; j++){
                System.out.printf(arr2d[i][j] + " ");
            }
            System.out.println();
        }
    }
}