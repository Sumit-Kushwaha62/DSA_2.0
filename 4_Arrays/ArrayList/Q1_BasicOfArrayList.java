// package 5_Arrays.ArrayList;

import java.util.ArrayList;

public class Q1_BasicOfArrayList {

    public static void print(ArrayList<Integer> list){
        for(int i = 0; i<list.size(); i++){
            System.out.print(list.get(i)+" ");

        }
    }


    public static int search(ArrayList<Integer> list, int target){
        for(int i = 0; i<list.size(); i++){
            if(list.get(i) == target){
                return i;

            }
        }
        return -1;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        // print(list);
        // System.out.println(list);


        // Search:
        System.out.println(search(list, 2));
        

        // Get Operation

        int element = list.get(2);
        System.out.println(element);

        // Delete
        list.remove(2);
        System.out.println(list);

        // Set
        list.set(2, 10);
        System.out.println(list);

        // is contains
        System.out.println(list.contains(1));
        System.out.println(list.contains(11));

// Size of An arraylist:

System.out.println(list.size());

// Loops on arraylist
print(list);

    }

}
