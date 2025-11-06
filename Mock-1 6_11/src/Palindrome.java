import java.util.ArrayList;
import java.util.List;

public class Palindrome {
    public static void main(String[] args) {
        char[][] arr = {
                {'a', 'x', 'a'},
                {'x', 'b', 'x'},
                {'a', 'x', 'a'}
        };

        listPalindromicString(arr);
    }

    static void listPalindromicString(char[][] a) {
        List<String> list = new ArrayList<>();
        helper(a, "", 0, 0, list,0);

        int max = 0;

        for(String s : list) {
            if(max < s.length()) {
                max = s.length();
            }
        }

        for(String s : list) {
            if(s.length() == max) {
                System.out.println(s);
            }
        }
    }

    static void helper(char[][] a, String s, int i, int j, List<String> l,int max) {
        if(i >= a.length && j >= a[0].length) {
            System.out.println("in");
            if(isPalindrome(s)) {
                System.out.println("true");
                if(max < s.length()) {
                    for(String s1 : l) {
                        if(s1.length() < s.length()) {
                            l.remove(s1);
                        }
                    }

                    l.add(s);
                    max = s.length();
                }
            }
            return;
        }

        s += a[i][j];
        if(isPalindrome(s) && !l.contains(s)) {
            l.add(s);
            max = Math.max(max, s.length());
        }

        if(i < a.length - 1) {
            helper(a, s, i+1, j, l, max);
        }


        if(j < a[0].length - 1) {
            helper(a, s, i, j+1, l, max);
        }



    }

    static boolean isPalindrome(String s) {
        for(int i = 0; i < s.length()/2; i++) {
            if(s.charAt(i) != s.charAt(s.length()-i-1)) {
                return false;
            }
        }
        return true;
    }
}
