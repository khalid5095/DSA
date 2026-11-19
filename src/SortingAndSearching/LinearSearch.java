package SortingAndSearching;

public class LinearSearch {
    static void linearSearch(int [] arr,int target){
        for (int i=0;i<arr.length; i++){
           if (arr[i]==target){
               System.out.println(target+" found  at index: "+i);
           }
        }
    }

    public static void main(String[] args) {
        int [] arr={1,3,4,5,6,3,6,7};
        int target=3;
        linearSearch(arr,target);
    }
}
