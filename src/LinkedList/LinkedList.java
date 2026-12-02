package LinkedList;
import java.util.Objects;
import Stack.Stack;
public class LinkedList {

    private Node head;
    private Node tail;

    public LinkedList(){
        this.head = null;
        this.tail = null;
    }
    public LinkedList(Object data){
        this.head = new Node(data);
        this.tail = head;
    }

    private static class Node {

        private final Object data;
        private Node next;

        public Node(Object data, Node next ){
            this.data = data;
            this.next = next;
        }

        public Node(Object data){
            this(data,null);
        }

    }

    /**
     * create and add item in the end of the Linked list.
     * @param value the item that added in the Node.
     */
    public void insertEnd(Object value){

        if (this.head == null){
            head = new Node(value);
            tail = head;
        }else {
            Node last = new Node(value);
            tail.next = last;
            tail = last;
        }
    }

    /**
     * create and insert Node in the beginning of the Linked list
     * @param value the value that used to make Node of List
     */
    public void insertBeginning(Object value){

        if (this.head == null){
            this.head = new Node(value);
            this.tail = this.head;
        }else {

            this.head = new Node(value, this.head);
        }
    }

    /**
     * Removes the first node whose data equals the given value.
     * @param value the value searched for . if it was null the first null node would remove
     * @return return true if delete was successful else false
     */
    public boolean deleteNode(Object value){
        Node current = this.head;
        Node previous = null;

        while (current != null){
            if (Objects.equals(current.data , value)){

               if (previous == null){
                   this.head = head.next;
               }else {
                   previous.next = current.next;
               }
                if (current.next == null){
                    tail = previous;

                }
                return true;
            }

            previous = current;
            current = current.next;
        }
        return false;
    }

    /**
     * search for items and see if they exist or not.
     * @param value used to search based on equals.
     * @return returns true if value exist .
     */
    public boolean searchNode (Object value){
        Node current = this.head;
        while (current != null){
            if (Objects.equals(current.data,value)){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * print Linked list from first to the last Node.
     */
    public void printList() {

        Node current = this.head;
        while(current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    /**
     * reverse list then print list then reverse it again.
     */
    public void printReverse() {

      reverseList();
      printList();
      reverseList();

    }

    /**
     * using stack and reverse whole list.
     */
    public void reverseList(){

        if (this.head == null){
            return;
        }
        Stack<Node> list = new Stack<>();
        Node current = this.head;
        while(current != null){

            list.push(current);
            current = current.next;
        }

        current =(Node)list.pop();
        this.head =current;
        while (!list.isEmpty()){

            current.next = (Node)list.pop();
            current = current.next;
        }
        this.tail = current;
        current.next = null;

    }
}
