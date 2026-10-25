

public class Q15_evenlyDivider {

    // Count how many digits in n evenly divide n
    public static int countDividingDigits(int n) {
        int original = Math.abs(n);
        int temp = original;
        int count = 0;

        while (temp != 0) {
            int digit = temp % 10;
            // Prevent division by zero and check if digit evenly divides original
            if (digit != 0 && original % digit == 0) {
                count++;
            }
            temp = temp / 10;
        }

        return count;
    }


    public static void main(String[] args) {
        int n = 4234538;
        System.out.println(countDividingDigits(n));
        
        
    }
}
