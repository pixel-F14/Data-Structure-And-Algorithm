package Queue;

public class CircularQueue {
    int front;
    int rear;
    Object[] data;

    public CircularQueue(int capacity) {
        this.data = new Object[capacity];
        this.front = 0;
        this.rear = 0;

    }

    public void enqueue(Object data) {
        if (rear - front < this.data.length) {
            this.data[rear++ % this.data.length] = data;

        } else {
            throw new ArrayIndexOutOfBoundsException("Queue is full");
        }
    }

    public Object dequeue() {
        if (rear > front) {
            return data[front++ % this.data.length];

        } else {
            throw new IllegalStateException("queue is empty");
        }

    }
}