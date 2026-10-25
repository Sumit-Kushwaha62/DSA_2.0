// package 5_Arrays.ArrayList;

import java.util.ArrayList;

public class Q1_BasicOfArrayList {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        System.out.println(list);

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

for(int i = 0; i<list.size(); i++){
    System.out.print(list.get(i)+" ");
}

    }

}
