package Array;

public class SmallestAndLargestFromArray {
    static void smallAndLargest(int [] arr){
        int smallest=Integer.MAX_VALUE;
        int largest=Integer.MIN_VALUE;
        if (arr==null || arr.length==0){
            System.out.println("Array is empty..");
            return;
        }
        for (int i : arr) {
            if (i>largest){
                largest=i;
            }
            if (i<smallest){
                smallest=i;
            }
        }
        System.out.println("Smallest number: "+smallest);
        System.out.println("Largest number: "+largest);
    }
    public static void main(String[] args) {
        int [] arr={12,3,15,56,84};
        //int [] arr= {};
        smallAndLargest(arr);
    }
}
