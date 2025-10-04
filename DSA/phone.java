import java.util.*;
public class phone {
    public static void main(String[] args) {
        List<String> result = new ArrayList<>();
        recursion(result,"","23");
        System.out.println(result);
    }
     static List<String> recursion(List<String> result, String p, String up) {
        if (up.length() == 0) {
            result.add(p);
            return result;
        }
        int k = 97; // default starting at 'a'
        char ch = up.charAt(0);
        if (ch == '2') {
            k = 97; // abc
        }
        if (ch == '3') {
            k = 100; // def
        }
        if (ch == '4') {
            k = 103; // ghi
        }
        if (ch == '5') {
            k = 106; // jkl
        }
        if (ch == '6') {
            k = 109; // mno
        }
        if (ch == '7') {
            k = 112; // pqrs
        }
        if (ch == '8') {
            k = 116; // tuv
        }
        if (ch == '9') {
            k = 119; // wxyz
        }
        if (ch == '7' || ch == '9') {
            for (int i = 0; i <= 3; i++) {
                recursion(result, p + (char)(k + i), up.substring(1));
            }
        } else {
            for (int i = 0; i <= 2; i++) {
                recursion(result, p + (char)(k + i), up.substring(1));
            }
        }
        return result;
    }
}
