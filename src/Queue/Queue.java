package Queue;
public class Queue {

    private final Object[] queue;
    private int first = 0 ;
    private int last = 0;


    public Queue (int capacity){
        this.queue = new Object[capacity];
    }

    /**
     * take an Object and add it at the end of the queue.
     * @param value the Object that used to add.
     */
    public void enqueue (Object value){
        if(last == queue.length){
            throw new IllegalStateException("queue is full");
        }
        queue[last++] = value;
    }

    /**
     * used to take and return the first item in the queue.
     * @return fist Object in the queue.
     */
    public Object dequeue(){
        if (first == last) throw new IllegalStateException("queue is empty");
        return queue[first++];
    }

    /**
     * show first item in the queue but did not delete it.
     * @return first item in the list.
     */
    public Object pick(){
        if (first == last) throw new IllegalStateException("queue is empty");
        return queue[first];
    }

}
