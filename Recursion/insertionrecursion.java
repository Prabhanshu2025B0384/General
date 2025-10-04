

public class insertionrecursion {
    public static void main(String[] args) {
        int [] arr={2,6,1,4,3,67,32};
        sort(arr,1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }

    }

    static void sort(int[] arr, int i) {
        if (i == arr.length ) {
            return;
        }
        int prev=i-1;
        int curr=arr[i];
        while(prev>=0 && arr[prev]>curr){
            int temp=arr[prev];
            arr[prev]=curr;
            arr[prev+1]=temp;

            prev--;
        }
        sort(arr,i+1);

    }
}