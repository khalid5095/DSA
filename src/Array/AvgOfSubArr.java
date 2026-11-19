package Array;

public class AvgOfSubArr {
    static void avgSubArr(int [] arr, int k){
                int windoSum = 0;
                int maxSum = Integer.MIN_VALUE;
                //first window
                for (int i = 0; i < k; i++) {
                    windoSum += arr[i];
                }
        System.out.println(windoSum / (double) k);

        //slide the window
                int starIndex=0;
                for (int i = k; i < arr.length; i++) {
                    windoSum+=arr[i];  // add new element
                    windoSum -= arr[i-k];//remover old element
                    System.out.println(windoSum / (double) k+"\t");
                }
            }

            public static void main(String[] args) {
                int [] arr={1,2,3,6,7,8,12};
                int k=3;
                avgSubArr(arr,k);
            }
        }