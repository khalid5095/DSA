package DSASheet;

import java.util.Arrays;

public class ChocolateDistributionProblem {
    static public int distribution(int[] arr, int m) {
        Arrays.sort(arr);
        int max_Diff = Integer.MAX_VALUE;
        for (int i = 0; i+m-1 <arr.length ; i++) {
            int diff=arr[i+m-1]-arr[i];

            if (max_Diff>diff){
                max_Diff=diff;
            }
        }
        return max_Diff;
    }

    public static void main(String[] args) {
        int [] arr={7, 3, 2, 4, 9, 12, 56};
        int m=5;
        System.out.println(distribution(arr,m));
    }
}
