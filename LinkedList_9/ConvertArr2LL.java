package LinkedList_9;
public class ConvertArr2LL {
   static class Node {
        int data;
        Node next;

        Node(int data1, Node next1) {
            this.data = data1;
            this. next = next1;
        }

        Node(int data1) {   // takes only one data a nd set next to null
           this. data = data1;
           this. next = null;
        }
   }
    private static Node ConverArr2LL(int[] arr) {  //This method takes an array and returns the head of the linked list created from that array
            Node head = new Node(arr[0]);           //create first node and head points to first node
            Node mover = head;                      //mover also points to head intially bbut it moves forward as we add nodes
            for (int i = 1; i < arr.length; i++) {
                Node temp = new Node(arr[i]);        //create new node ex- 2->4->null
                mover.next = temp;                   //mover points to node2
                mover = temp;                        //temps point to new node which is arr[1] =4
            }
            return head;                          // returned head bcoz we want complete linkedlist from head
        }
        public static void main(String[] args) {
            int[] arr = {2, 4, 5, 3};
            Node head = ConverArr2LL(arr);       // this calls conversion method that create ll and return node
            System.out.print(head.data);

            /*instead of line 30 write this for printing entire linked list


              Node temp=head;
            while(temp!=null){
                  System.out.print(temp.data +" ");
                  temp=temp.next;

             */
        }
    }



