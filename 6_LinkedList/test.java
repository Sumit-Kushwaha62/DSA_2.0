
// ## Operations on LinkedList:

import java.util.LinkedList;

public class test {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void print() {
        if (head == null) {
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void countDivisor(int n) {
        for (int i = 1; i <= n/2; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");

            }
        }

        
    }

    public static void main(String[] args) {
        // BasicsOfLinkedlist ll = new BasicsOfLinkedlist();

        // ll.addAtFirst(2);
        // ll.addAtFirst(1);
        // ll.addAtLast(3);
        // ll.addAtLast(4);

        countDivisor(36);

    }
}
