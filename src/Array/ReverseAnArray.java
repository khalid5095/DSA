package Array;

import java.util.Arrays;

public class ReverseAnArray {
    //reverse array using another array
    static public void reverseArr(int [] arr, int [] reverse){
        int j=0;
        for (int i=arr.length-1; i>=0; i--){
            reverse[j]=arr[i];
            j++;
        }
    }
    // Reverse array without using another array
    static public void reverseArray(int [] arr){
        int j=arr.length-1;
        int temp;
        for (int i = 0; i < j; i++) {
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 3, 5, 7, 9, 18};
//        int [] reverse=new int[arr.length];
//        reverseArr(arr,reverse);
//        System.out.println(Arrays.toString(reverse));
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}