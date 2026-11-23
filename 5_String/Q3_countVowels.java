public class Q3_countVowels {


public static void test(int n){
    for(int i = 0; i<n; i++){
        System.out.println(n); 
    }
}


    public static void countCharacter(String str){

        int vowel = 0;
        int Consonant = 0;
        str = str.toLowerCase();
            
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);

            
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowel++;
            }else{
                Consonant++;
            }
        }
        System.out.println(vowel);
        System.out.println(Consonant);
    }
    public static void main(String[] args) {
        String str = "sumit";


        countCharacter(str);

    }
}











