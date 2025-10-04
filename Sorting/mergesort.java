import java.util.Arrays;


public class mergesort {
    public static void main(String[] args){
        int[] h={12,4,13,6,7};



        System.out.print(Arrays.toString(sort(h)));

    }
    static int[] sort(int[] arr){
        if(arr.length==1){
            return arr;
        }
        int mid=(arr.length)/2;
        int [] left=sort(Arrays.copyOfRange(arr, 0,mid ));
        int [] right=sort(Arrays.copyOfRange(arr, mid,arr.length ));

        return merge(left,right);
    }
    static int[] merge(int[] L,int[] R){
        
        int[] arr=new int[L.length+R.length];
        int i=0;
        int j=0;
        int k=0;
        while(i<L.length&&j<R.length) {
            if (L[i] < R[j]) {
                arr[k] = L[i];
                i++;
                k++;
            } else {
                arr[k] = R[j];
                j++;
                k++;
            }
        }
        {while(i<L.length){
                arr[k]=L[i];
                i++;
                k++;
            }
            while(j<R.length){
                arr[k]=R[j];
                j++;
                k++;
        }
        
    }
    return arr;
}
}

