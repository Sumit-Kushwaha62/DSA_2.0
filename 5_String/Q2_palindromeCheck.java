

import java.util.*;

public class Q2_palindromeCheck {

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


    public static boolean checkPalindrome(String str){

        int left = 0;
        int right =  str.length()-1;

        while(left < right){
            if(str.charAt(left) != str.charAt(right)){
                return false;


            }

            left++;
            right--;
        }
        return true;


    }

    public static void main(String[] args) {
        String str = "racecar";
        System.out.println(isPalindrom(str));

       

    }
}
