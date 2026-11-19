package Array;

public class MaxSumSubArr {
    //slide window approach
   static void maxSum(int[] arr, int k) {
        int windoSum = 0;
        int maxSum = Integer.MIN_VALUE;
        //first window
        for (int i = 0; i < k; i++) {
            windoSum += arr[i];
        }
        maxSum=windoSum;
        //slide the window
       int starIndex=0;
        for (int i = k; i < arr.length; i++) {
            windoSum+=arr[i];  // add new element
            windoSum -= arr[i-k];//remover old element
           // maxSum=Math.max(windoSum,maxSum);
            if (windoSum>maxSum){
                maxSum=windoSum;
                starIndex=i-k+1;
            }
        }
       System.out.println("Max Sum: "+maxSum);
       System.out.println("SubArray: ");
       for(int i=starIndex; i<starIndex+k; i++){
           System.out.print(arr[i]+"\t");
       }
    }

    public static void main(String[] args) {
        int [] arr={1,12,3,4,5,3,7,-86,90,-85};
        int k=3;
        maxSum(arr,k);
    }
}
