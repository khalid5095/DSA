package SortingAndSearching;

public class MergeSort {
    private static void merge(int[] arr, int s, int mid, int e) {
        int n1=mid-s+1;
        int n2=e-mid;
        int [] lArr=new int[n1];
        int [] rArr=new int[n2];
        //copy element
        for (int x=0; x<n1; x++){
            lArr[x]=arr[s+x];
        }
        for (int x=0; x<n2; x++){
            rArr[x]=arr[mid+1+x];
        }
        int i=0;
        int j=0;
        int k=s;
        while (i<n1 && j<n2){
            if (lArr[i]<=rArr[j]){
                arr[k]=lArr[i];
                i++;
            }else{
                arr[k]=rArr[j];
                j++;
            }
            k++;
        }
        //copy remaining
        while (i<n1){
            arr[k]=lArr[i];
            i++;
            k++;
        }
        while (j<n2){
            arr[k]=rArr[j];
            j++;
            k++;
        }
    }
    private static void mergeSort(int[] arr, int s, int e) {
      if (s<e){
          int mid=s+(e-s)/2;
          mergeSort(arr,s,mid);
          mergeSort(arr,mid+1,e);
          merge(arr,s,mid,e);
      }
    }

    public static void main(String[] args) {
        int [] arr={3,5,6,3,1,2,4};
        System.out.println("Before sorting:");
        for (int i : arr){
            System.out.print(i+"\t");
        }
        System.out.println();
        mergeSort(arr,0,arr.length-1);
        System.out.println("After sorting:");
        for (int i : arr){
            System.out.print(i+"\t");
        }
    }
}
