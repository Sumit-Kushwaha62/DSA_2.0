public class Q1_reverse_aString {

    public static String reverse(String str) {

        int left = 0;
        int right = str.length() - 1;

        char[] charArray = str.toCharArray();

        while (left < right) {

            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;

            left++;
            right--;
        }

        return new String(charArray);

    }

    public static void main(String[] args) {

        String str = "This is the test string!";

        System.out.println(reverse(str));

    }
}




