package Array;

import java.util.ArrayList;

public class MaxAndMin {
    static public ArrayList<Integer> maxmin(int [] arr){
        if (arr==null || arr.length==0){
            throw new IllegalArgumentException("Array cannot be null");
        }
        int min=arr[0];
        int max=arr[0];
        for (int i=1;i<arr.length; i++){
            if (arr[i]<min){
                min=arr[i];
            }
            if (arr[i]>max){
                max=arr[i];
            }
        }
        ArrayList<Integer>result=new ArrayList<>();
        result.add(min);
        result.add(max);
        return result;
    }

    public static void main(String[] args) {
        int [] arr={17,9,18,4,42,55,19};
        System.out.println(maxmin(arr));
    }
}
