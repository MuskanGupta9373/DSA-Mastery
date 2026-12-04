package LinkedList_9;
class Node{
    int data;
    Node next; //next stores the reference of another Node object, not an integer thats ehy node data type

    Node(int data1, Node next1) { // constructor that take next data address and current data
    this.data=data1;              // data1  is value to store
    this.next=next1;             // next1 reference to next node
    }

    Node (int data1) {          // this constructor take one argument means next is null
        this.data=data1;
        this.next=null;
    }

};
public class BasicsOfLL {
    static void main(String[] args) {
        int[]arr={2,4,5,3};
        Node y=new Node(arr[3]);     //creating node call secod constuctor as 3->null as at index3 3 is stored
        System.out.print(y.data);      // y.data access value inside node
    }
}
