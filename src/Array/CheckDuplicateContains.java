package Array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CheckDuplicateContains {
    //using hashset
    public static boolean checkDuplicate(int [] arr) {
        Set<Integer> set = new HashSet<>();
        for (int i : arr) {
            if (!set.add(i)){
                return true;
            }
        }
        System.out.println(Arrays.toString(arr));
        return false;
    }
    //using sorting technique
    public static boolean checkDup(int [] arr){
        Arrays.sort(arr);
        for (int i=1; i<arr.length; i++){
            if (arr[i]==arr[i-1]){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int [] arr={1,1};
        System.out.println(checkDuplicate(arr));
        System.out.println(checkDup(arr));
    }
}
