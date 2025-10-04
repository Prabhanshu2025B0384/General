import java.util.Arrays;

public class Insertionsort{
    public static void main(String[] args){
        int[] arr={2,6,1,4,3,67,32};
        int n=arr.length;
        for(int i=1;i<n;i++){
            int prev=i-1;
            int curr=arr[i];
            while(prev>=0 && arr[prev]>curr){
                int temp=arr[prev];
                arr[prev]=curr;
                arr[prev+1]=temp;
                prev--;
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}