package Array;

public class SumOfOddNum {
    //find count of odd num
    //sum of odd number
    //avg of odd number
    static void sumAvgOfOdd(int [] arr){
        int count=0;
        int sum=0;
        int avg=0;
        for (int i=0; i< arr.length;i++){
            if (arr[i]%2!=0){
                count++;
                sum+=arr[i];
            }

        }
        System.out.println("sum of odd number is: "+sum);
        System.out.println("count of odd numberr: "+count);
        avg=sum/count;
        System.out.println("Avarage of odd number: "+avg);
    }
    public static void main(String[] args) {
        int[] nums={1,3,5,7,9,11};
        sumAvgOfOdd(nums);
    }
}
