import java.util.List;
import java.util.ArrayList;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> list = new ArrayList<String>();

        for (int i = 0; i < digits.length(); i++) {
            String ch = String.valueOf(digits.charAt(i));

            if (ch.equals("2")) {
                list.add("abc");
            }
            if (ch.equals("3")) {
                list.add("def");
            }
            if (ch.equals("4")) {
                list.add("ghi");
            }
            if (ch.equals("5")) {
                list.add("jkl");
            }
            if (ch.equals("6")) {
                list.add("mno");
            }
            if (ch.equals("7")) {
                list.add("pqrs");
            }
            if (ch.equals("8")) {
                list.add("tuv");
            }
            if (ch.equals("9")) {
                list.add("wxyz");
            }
        }

        List<String> lists = new ArrayList<String>();
        int sizeques = list.size();
        lists.add(""); // start with empty string

        for (int j = 0; j < digits.length(); j++) {
            int sizeanswer = lists.size();
            for (int k = 0; k < sizeanswer; k++) {
                for (int l = 0; l < sizeques; l++) {
                    for (int m = 0; m < list.get(l).length(); m++) {
                        lists.set(k, String.valueOf(list.get(l).charAt(m)) + lists.get(0));
                    }
                }
            }
        }

        return lists;
    }
}
