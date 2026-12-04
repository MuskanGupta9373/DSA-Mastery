package LinkedList_9;

public class LengthofLL {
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
    private static int LengthOfLL(Node head) {  //This method receives the head of a linked list and returns the total number of nodes
        int cnt = 0;                            //variable that count nodes
        Node temp = head;                       //initially it point to first node
        while (temp != null) {
            temp = temp.next;                    //move temp to next node
            cnt++;
        }
        return cnt;
    }

    public static void main(String[] args) {
        Node head = new Node(12);
         head.next = new Node(14);
         head.next.next = new Node(15);
         head.next.next.next = new Node(31);
        System.out.print(LengthOfLL(head));  //calls lengthofLL method and give number of nodes it contain
    }
}
