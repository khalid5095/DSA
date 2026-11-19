package SortingAndSearching;


import java.util.Arrays;

public class SelectionSort {
    static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    static void selectionSort(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int minIndex=i;
            for (int j = i+1; j <nums.length-1 ; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }
            }
                swap(nums,minIndex,i);
        }
    }
    static void selectionSort1(int[] nums) {
        for (int i = nums.length - 1; i > 0; i--) {

            int max = 0;

            for (int j = 1; j <= i; j++) {

                if (nums[max] < nums[j])
                    max = j;
            }

            swap(nums, max, i);
        }
    }

    public static void main(String[] args) {
        int [] nums={4,5,1,3,2};
        //selectionSort(nums);
        selectionSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}
