
//package 5_String;
import java.util.*;

public class PalindromeCheck {

    public static void print(String name) {
        for (int i = 0; i < name.length(); i++) {
            System.out.print(name.charAt(i));
        }
        System.out.println();
    }

    public static boolean isPalindrom(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;

    }

    public static String rev(String s) {
        String r = " ";
        for (int i = s.length() - 1; i >= 0; i--) {
            r += s.charAt(i);
        }
        return r;
    }

    public static String rev2(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }



    
    public static String rev3(String s) {

        StringBuilder sb = new StringBuilder(s);

        sb.reverse();
        return sb.toString();

    }
    

    public static void main(String[] args) {
        // String str = "racecar";
        // System.out.println(isPalindrom(str));

        String name = "Sumit Kushwaha";

        // rev2(name);

        System.out.println(rev3(name));

    }
}
