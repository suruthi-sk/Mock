import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Message {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();

        validMessage(s, t);

    }

    private static void validMessage(String s, String t) {
        int i = 0;
        int j = 0;
        boolean isNext = false;
        String str = "";
        int min = Integer.MAX_VALUE;
        List<String> list = new ArrayList<>();

        while(i <= s.length()) {
            //System.out.println(str);
            if(j == t.length()) {
                if(min >= str.length()) {
                    list.add(str);
                    min = str.length();
                    j = 0;
                    str = "";
                    i--;
                }
            }else if(i == s.length()) {
                break;
            }else if(s.charAt(i) == t.charAt(j)) {
                str += s.charAt(i);
                j++;
            } else if(s.charAt(i) == t.charAt(0) && j == 1) {
                i++;
                continue;
            }
            else {
                if(str.length() >= 1) {
                    str += s.charAt(i);
                }
            }
            i++;
        }

        for(String ss : list) {
            if(ss.length() == min) {
                System.out.println(ss);
            }
        }

    }
}
