public class Q17_LeapYear {

    public static void checkYear(int year){
        if ((year % 4 == 0 && year % 100 != 0 ) || (year % 400 == 0)){
            System.out.println("It's a leap year");
        }else{
            System.out.println("not a leap year");
        }
    }

    public static void main(String[] args) {
        int year = 2028;
        //System.out.println(checkYear(year));

        checkYear(year);
    }
}
