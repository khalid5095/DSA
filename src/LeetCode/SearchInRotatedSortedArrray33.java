package LeetCode;

public class SearchInRotatedSortedArrray33 {
    public static int search(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            if (nums[mid]==target){
                return mid;
            }
            // check if left half is sorted
            if (nums[low]<=nums[mid]){
                if (nums[low]<=target && target<nums[mid]){
                    high=mid-1;
                }else {
                    low=mid+1;
                }
            }else {
                // check if right half is sorted
                if (nums[mid]<target && target<=nums[high]){
                    low=mid+1;
                }else {
                    high=mid-1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int [] arr={1};
        int target=1;
        System.out.println(search(arr,target));
    }
}
