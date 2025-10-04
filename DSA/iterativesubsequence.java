import java.util.*;
import java.text.*;
public class iterativesubsequence {
    public static void main(String[] args) {
        int[] arr={1,2,2};
        System.out.println(subsets(arr));


    }
    static List<List<Integer>> subsets(int[] arr){
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        int index=2;

        for(int j=0;j<arr.length;j++){
            int size=outer.size();
            if(j!=2){
                for(int i=0;i<size;i++){
                    List<Integer> temp=new ArrayList<>(outer.get(i));
                    temp.add(arr[j]);
                    outer.add(temp);
                }


            }
            else{
                for(int i=size/2;i<size;i++){
                    List<Integer> temp=new ArrayList<>(outer.get(i));
                    temp.add(arr[j]);
                    outer.add(temp);
                }


            }

        }







        return outer;
    }


}