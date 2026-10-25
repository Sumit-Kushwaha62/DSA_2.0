public class test {

    public static int count(int n){
        int countNum = 0;
if(n == 0){
    return 1;
}
n = Math.abs(n);

        while(n != 0){
            n = n/10;
            countNum++;
        }
        return countNum;
    }





    public static int count_1(int n){
        int count = 0;
        n = Math.abs(n);
        while(n != 0){
            int last_digit = n%10;
            if(last_digit % 2 != 0){
                count++;
            }
            n = n/10;
        }
        return count;
    }



    public static int reverse(int n){
        int count = 0; 
        int rev = 0;
        while(n != 0){
            int last_digit = n%10;
             rev = (rev*10 ) +last_digit;
            n = n/10;

        }
        return  rev;
    }


    public static boolean palindrom(int n){
        int original = n;
        int rev = 0;

        while (n != 0 ) {
            int last_digit = n%10;
            rev = (rev*10)+last_digit;
            n = n/10;
        }
        if(original == rev){
            return true;
        }else{
            return false;
        }
    }



    public static int largest(int n){
        int max = Integer.MIN_VALUE;

        while (n != 0) {
            int last_digit = n%10;
            if(last_digit > max){
                max = last_digit;
            }
            n = n/10;
            
        }
        return max;
    }

    public static long factorial(int n){
        long fact = 1;

        if(n == 1){
            return 1;   
        }
        for(int i = 2; i<=n; i++){
             fact = fact * i;
        }
        return fact;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(factorial(n));
        
    }
}
