package LinkedList;

import java.util.Objects;

public class LinkedList2way {

    private Node2Way head;
    private Node2Way tail;

    public LinkedList2way(Object value) {
        this.head = new Node2Way(value, null, null);
        this.tail = head;
    }

    public LinkedList2way(){
        this.head = null;
        this.tail = null;
    }
    private static class Node2Way {

        Object data;
        Node2Way next;
        Node2Way previous;

        public Node2Way(Object data, Node2Way previous, Node2Way next) {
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
    public void insertEnd(Object value) {
        if (this.head == null){
            this.head = new Node2Way(value,null , null);
            this.tail = this.head;
        }else {

            Node2Way current = new Node2Way(value, tail, null);
            tail.next = current;
            tail = current;
        }
    }

    /**
     * insert item in the beginning of the list and change the head of the list.
     *
     * @param value the param that save in the list. can be Object or anything.
     */
    public void insertBeginning(Object value) {

    if (head== null){
        this.head = new Node2Way(value,null , null);
        this.tail = this.head;
    }else {
        Node2Way current = new Node2Way(value, null, head);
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
    public boolean deleteNode(Object value) {

        Node2Way current = searchNode(value);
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
    private Node2Way searchNode(Object value) {
        Node2Way current = this.head;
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

        Node2Way current = this.head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    /**
     * print list backward.
     */
    public void printReverse() {
        Node2Way current = this.tail;
        while (current != null) {
            System.out.println(current.data);
            current = current.previous;
        }
    }
}