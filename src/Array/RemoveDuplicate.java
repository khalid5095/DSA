package Array;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicate {
    public static void unique(int [] arr){
        List<Integer>uniqueNum=new ArrayList<>();
        for (int i=1; i<arr.length; i++){
            if (arr[i-1]==arr[i]){
                continue;
            }
            uniqueNum.add(arr[i-1]);
        }
        uniqueNum.add(arr[arr.length-1]);
       for (int i : uniqueNum){
           System.out.print(i+" ");
       }
    }
    static int removeDuplicate(int [] arr){
        if (arr.length==0){
            return 0;
        }
        int j=1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i]!=arr[i-1]){
                arr[j]=arr[i];
                j++;
            }
        }
        return j;
    }
    public static void main(String[] args) {
        int [] arr={1,2,2,3,3,4,5};
        //unique(arr);
//        int k = removeDuplicate(arr);
//        for (int i=0; i<k; i++) {
//            System.out.print(arr[i]+"\t");
//        }

    }
}
