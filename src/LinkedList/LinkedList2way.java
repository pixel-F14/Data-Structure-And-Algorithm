package LinkedList;

import java.util.Objects;

public class LinkedList2way<T> {

    private Node2Way<T>  head;
    private Node2Way<T>  tail;

    public LinkedList2way(T value) {
        this.head = new Node2Way<>(value, null, null);
        this.tail = head;
    }

    public LinkedList2way(){
        this.head = null;
        this.tail = null;
    }
    private static class Node2Way<T>  {

        T data;
        Node2Way<T>  next;
        Node2Way<T>  previous;

        public Node2Way(T data, Node2Way<T>  previous, Node2Way<T>  next) {
            this.data = data;
            this.previous = previous;
            this.next = next;
        }

    }

    /**
     * insert item in the end of the list.
     *
     * @param value the param that save in the list. can be Object or anything.
     */
    public void insertEnd(T value) {
        if (this.head == null){
            this.head = new Node2Way<>(value, null, null);
            this.tail = this.head;
        }else {

            Node2Way<T>  current = new Node2Way<>(value, tail, null);
            tail.next = current;
            tail = current;
        }
    }

    /**
     * insert item in the beginning of the list and change the head of the list.
     *
     * @param value the param that save in the list. can be Object or anything.
     */
    public void insertBeginning(T value) {

    if (head== null){
        this.head = new Node2Way<>(value, null, null);
        this.tail = this.head;
    }else {
        Node2Way<T>  current = new Node2Way<>(value, null, head);
        head.previous = current;
        head = current;
        }
    }

    /**
     * find and delete the first item that is exactly like value.
     *
     * @param value use this param to find right node
     * @return return true if delete was successful.
     */
    public boolean deleteNode(T value) {

        Node2Way<T>  current = searchNode(value);
        if (current != null) {

            if (current.previous != null) {
                current.previous.next = current.next;
            } else {
                this.head = current.next;
            }
            if (current.next != null) {
                current.next.previous = current.previous;
            } else {
                this.tail = current.previous;
            }
            return true;
        }
        return false;
    }

    /**
     * search all the list to find the right Node.
     *
     * @param value used to search data in the Nodes.
     * @return return Node if find it else return null.
     */
    private Node2Way<T>  searchNode(T value) {
        Node2Way<T>  current = this.head;
        while (current != null) {
            if (Objects.equals(current.data, value)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * print all list.
     */
    public void printList() {

        Node2Way<T>  current = this.head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    /**
     * print list backward.
     */
    public void printReverse() {
        Node2Way<T>  current = this.tail;
        while (current != null) {
            System.out.println(current.data);
            current = current.previous;
        }
    }
}