package LinkedList_9;
public class LLByKk {
    private Node head;            //for inserting first
    private Node tail;            //in last
    private int size;

    public LLByKk() {           //constructor which is called directly when we create object of class
        this.size = 0;
    }

                   //1.)INSERTION AT FRIST CODE <<<
    public void insertFirst(int value) {            //this method receive value we want to insert

        Node node = new Node(value);                 //create a node
        node.next = head;
        head = node;                            //makes new node the first node
        if (tail == null) {
            tail = head;
        }
        size++;
    }  //>>>

                   //2.)INSETION AT LAST CODE<<<<
    public void insertLast(int value) {
        if (tail == null) {       //checking whether list is empty.tail=null means list is empty, so inserting last is the same as inserting first so in next line we called insertFirst
            insertFirst(value);
            return;
        }

        Node node = new Node(value);     //create a new node
        tail.next = node;                  //connect old tail with next node
        tail = node;                       //now  next node becomes tail
        size++;
    } //>>>

               //3.)INSERTION AT RANDOM POSITION CODE<<<<
    public void insert(int value, int index) { //value we want to inseet at position=index
        if (index == 0) {                       //if we have to insert at beginning call insertFirst method
            insertFirst(value);
            return;
        }
        if (index == size) {                // check if we want to insert at end .call insertLast method
            insertLast(value);
            return;
        }
        Node temp = head;                    // start checking from head AND REACH ONE INDEX BEFORE INSERTED INDEX
        for (int i = 1; i < index; i++) {    //moves temp until it reaches the node just before the index where we want to insert the new node
            temp = temp.next;
        }

        Node node = new Node(value, temp.next);   //create a node and pass value
        temp.next = node;                         // node that we created
        size++;
    } //>>>


                     //RECURSIVE INSERTION<<<

    public void insertRec(int value, int index) {  //Starts the recursive process. value is data we want to inseet and index is position
        head = insertRec(value, index, head); //calls the second insertRec() method and passes three arguments head bcoz recursive method return node if we want to insert at ind=0,we have to update head
    }

    private Node insertRec(int val, int index, Node node) {   //performs the insertion using recursion
        if (index == 0) {                                      //base condition we have reached the position where the new node should be inserted
            Node temp = new Node(val, node);                 // create node value of node will be val that is passed and next will be node
            size++;                                        //  after insertion size increases

            if (temp.next == null) {           //checks whether newl created node is last node
                tail = temp;
            }
            return temp;                    // return inserted node
        }

        node.next = insertRec(val, index - 1, node.next); //5.next=9
        return node;       // ex- return 9 s it is called from 5
    }//>>>

                 //5.) DELETE FROM LAST POSITION <<<

    public int deleteLast() {
        if (size <= 1) {          // this handles 2 cases when list is empty and when only one node is present it will same as deleting first node
            return deleteFirst();
        }

        Node secondLast = get(size - 2);  //for reaching one value before inserting
        int value = tail.value;           //tail.value accesses the last node's value
        tail = secondLast;
        tail.next = null;                 //discoonect last node and point new tail to null
        return value;
    }  //>>>

                //6.) DELETE FROM PARTICULAR POSITION<<<
    public int delete(int index) {   //index is node that we want to delete
        if (index == 0) {            //if dletion of first node
            return deleteFirst();
        }
        if (index == size - 1) {     //if deletion of last node
            return deleteLast();
        }

        Node prev = get(index - 1);   //This line finds the node just before the node we want to delete
        int value = prev.next.value;
        prev.next = prev.next.next;   //8 pr tha toh prev.net yani 5 .next yani last 9 this remove node from ll
        size--;
        return value;
    }   //>>>

                          //7.) FINDING VALUE AT PARTICULAR INDEX <<<
    public Node find(int value) {     // node is return type not int is return type
        Node node = head;             //creating refernce variable
        while (node != null) {         //node points to a valid node or node become null, continue searching
            if (node.value == value) {  //checks whether the current node's value matches the value we want to find
                return node;
            }
            node = node.next;     //move forward
        }
        return null;      //if loop finishes and nothing is found
    }  //>>>

    public Node get(int index) {                           //its returning node type AND this fxn is common for all deletion operation
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }  //72-77 is common for all deletion operation

                 //4.)DELETION FROM FIRST POSITION<<<
    public int deleteFirst() {
        int value = head.value;           //t stores the value of the first node in a variable called value
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;                          //we deleted node so size decreses
        return value;                    //it return deleted node  which was sytored in int value
    }   //>>>.


                        //1.1)DISPLAY CODE <<<
    public void display() {
        Node temp = head;      //use temp to traverse entire linked list
        while (temp != null) {
            System.out.print(temp.value + "-> ");    //print current node value
            temp = temp.next;
        }
        System.out.println("END");
    }  //>>>

    private class Node {
        private int value;
        private Node next;

        public Node(int value) {

            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    //REMOVE DUPLICATES
    public void duplicates() {
        Node node = head;  //start node checking from head

        while (node.next != null) {              //iterate to last element

            if (node.next != null && node.value == node.next.value) {
                node.next = node.next.next;
                size--;   //as nodes are deleted so size decreases
            } else {
                node = node.next;
            }
        }
        tail = node;
        tail.next = null;
    }

                 //MERGE TWO SORTED LINKED LIST

    public static LLByKk merge(LLByKk first, LLByKk second) {   // LL because its returning linked list
        Node f = first.head; // f means  heaad1
        Node s = second.head;// s means head2

        LLByKk ans = new LLByKk();

       while(f!=null && s!=null)  // RUN WHILE BOTH LIST STILL AHVE NODE
       { if (f.value < s.value) {
            ans.insertLast(f.value);
            f = f.next;
        }
        else {
            ans.insertLast(s.value);
            s = s.next;
        }
    }
    while(f!=null)  // REMAINING NODE OF FORST LIST
    {
        ans.insertLast(f.value);
        f=f.next;
    }

    while(s!=null)  // REMAINING OF SECOND
    {
        ans.insertLast(s.value);
        s=s.next;
    }
     return ans;
}
    public static void main(String[] args) {
       LLByKk list = new LLByKk();
       list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
       list.insertFirst(17);
        list.insertLast(99);
        list.display();                   //FOR DISPLAYING LINKEDLIST
        list.insertLast(99);        //FOR INSERTON AT LAST
        list.insert(100,3);   // INSERTION AT RANDOM INDEX
        list.display();
       System.out.println(list.deleteFirst());  //DELETION FROM FIRST
        list.display();
        System.out.println(list.deleteLast());   //DELETRION FROM LAST
        list.display();
        System.out.println(list.delete(2));  //DELETION FROM PARTICULAR POSITION
        list.display();
        list.insertRec(88,2);       //RECURSIVE INSERTION
        list.display();
        list.duplicates();                    //REMOVE DUPLICATES
        list.display();

        // FOR MERGE TEO SORRTED LIKED LIST
        /*LLByKk first =new LLByKk();
        LLByKk second= new LLByKk();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);

        LLByKk ans=LLByKk.merge(first,second);
        ans.display();*/


    }
}
