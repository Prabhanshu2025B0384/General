import java.util.*;
import java.text.*;
public class subset {
    public static void main(String[] args) {
        subset("","abc");

    }

    static void subset(String p , String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char a=up.charAt(0);
         subset(p+a , up.substring(1));
         subset(p, up.substring(1));

    }
}