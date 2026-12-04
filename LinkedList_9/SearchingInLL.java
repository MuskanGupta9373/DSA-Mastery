package LinkedList_9;

public class SearchingInLL {
    static class Node {
        int data;
        Node next;

        Node(int data1, Node next1) {
            this.data = data1;
            this.next = next1;
        }

        Node(int data1) {
            this.data = data1;
            this.next = null;
        }
    }
    private static int checkIfPresent(Node head, int val) {    //node head is for receive first node and int val means value we want to search .return1 if value present otherwise 0
        Node temp = head;
        while (temp != null) {
            if (temp.data == val) return 1;  //check whether vallue matches or not temp.data is dta in current node
            temp = temp.next;
        }
        return 0;
    }
    public static void main(String[] args) {
        Node head = new Node(12);
        head.next = new Node(5);
        head.next.next = new Node(8);
        head.next.next.next = new Node(7);

        System.out.print(checkIfPresent(head, 5));  // 5 is value we wan to search for
    }
}