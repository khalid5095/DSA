package Array;

public class SecondLargest {
    static void largestAndSecondLargest(int [] arr){
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for (int i : arr){
            if (largest<i){
                secondLargest=largest;
                largest=i;
            }
            if (i<largest && i>secondLargest){
                secondLargest=i;
            }
        }
        System.out.println("Largest: "+largest);
        System.out.println("Second Largest: "+secondLargest);
    }
    public static void main(String[] args) {
        int[] arr = { 3, 5,122, 27, 8};
        largestAndSecondLargest(arr);
    }
}
