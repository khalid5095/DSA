package Array;

import java.util.Arrays;

public class MaxSumSubArray {
    //brute force(O(n^3))
    static int maxSumSubArr(int [] arr){
        int maxSum=Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j <arr.length ; j++) {
                int sum=0;
                for (int k = i; k <=j ; k++) {
                    sum+=arr[k];
                }
                if (sum>maxSum){
                    maxSum=sum;
                }
            }
        }

        return maxSum;
    }
    //brute force(O(n^2))
    static int maxSumSubArr2(int [] arr){
        int maxSum=Integer.MIN_VALUE;
        int start=0;
        int end=0;
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = i; j <arr.length ; j++) {
                sum += arr[j];
                if (sum>maxSum){
                    maxSum=sum;
                    start=i;
                    end=j;
                }
            }
        }
        System.out.println(Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
        return maxSum;
    }
    // KADANES'S ALGORITHM (O(N))
    public static int maxSumSubArrKadane(int [] arr){
        int maxSum=arr[0];
        int sum=arr[0];
        int star=0;
        int end=0;
        int tempStart=0;
        for (int i=1; i<arr.length; i++){
            if (sum==0){
                tempStart=i;
            }
            if (sum>=0){
                sum+=arr[i];
            }else {
                sum=arr[i];
            }
            if (sum>maxSum){
                maxSum=sum;
                star=tempStart;
                end=i;
            }
        }
        System.out.println(Arrays.toString(Arrays.copyOfRange(arr,star,end+1)));
        return maxSum;
    }
    public static void main(String[] args) {
        int [] arr={3,10,-6,-7,12,7,-16};
       /// System.out.println(maxSumSubArr(arr));
        System.out.println(maxSumSubArr2(arr));
        System.out.println(maxSumSubArrKadane(arr));
    }
}
