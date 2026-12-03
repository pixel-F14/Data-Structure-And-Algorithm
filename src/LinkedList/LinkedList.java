package LinkedList;
import java.util.Objects;
import Stack.Stack;
public class LinkedList <T>{

    private Node<T> head;
    private Node<T> tail;

    public LinkedList(){
        this.head = null;
        this.tail = null;
    }
    public LinkedList(T data){
        this.head = new Node<>(data);
        this.tail = head;
    }

    private static class Node<T> {

        private final T data;
        private Node<T> next;

        public Node(T data, Node<T> next ){
            this.data = data;
            this.next = next;
        }

        public Node(T data){
            this(data,null);
        }

    }

    /**
     * create and add item in the end of the Linked list.
     * @param value the item that added in the Node.
     */
    public void insertEn(T value){

        if (this.head == null){
            head = new Node<>(value);
            tail = head;
        }else {
            Node<T> last = new Node<>(value);
            tail.next = last;
            tail = last;
        }
    }

    /**
     * create and insert Node in the beginning of the Linked list
     * @param value the value that used to make Node of List
     */
    public void insertBeginning(T value){

        if (this.head == null){
            this.head = new Node<>(value);
            this.tail = this.head;
        }else {

            this.head = new Node<>(value, this.head);
        }
    }

    /**
     * Removes the first node whose data equals the given value.
     * @param value the value searched for . if it was null the first null node would remove
     * @return return true if delete was successful else false
     */
    public boolean deleteNode(T value){
        Node<T> current = this.head;
        Node<T> previous = null;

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
    public boolean searchNode (T value){
        Node<T> current = this.head;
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

        Node<T> current = this.head;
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
        Stack<Node<T>> list = new Stack<Node<T>>();
        Node<T> current = this.head;
        while(current != null){

            list.push(current);
            current = current.next;
        }

        current =list.pop();
        this.head =current;
        while (!list.isEmpty()){

            current.next = list.pop();
            current = current.next;
        }
        this.tail = current;
        current.next = null;

    }
}
