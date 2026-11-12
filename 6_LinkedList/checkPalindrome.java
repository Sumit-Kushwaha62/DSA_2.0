import java.util.LinkedList;

public class checkPalindrome {

   public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
   }

   public static Node tail;
   public static Node head;


   public void print(){
    if(head == null){
        System.out.println("LinkedList is empty!!");
        return;
    }

    Node temp = head;

    while(temp != null){
        System.out.print(temp.data+" -->");
        temp = temp.next;
    }
    System.out.println("null");
   }
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();

        ll.add(1);
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.add(5);
       ll.print();

    }
} 