public class Arrcheck {
    public static void main(String[] args) {
        float a=5,b=2;
        float x=(int)(a/b);
        System.out.println(x);
    }
    static boolean check(int[] arr, int k){
        if(k==arr.length-1){
            return true;
        }
        if(arr[k]<arr[k+1]){
            return check(arr,k+1);
        }
        else{
            return false;
        }
    }
}