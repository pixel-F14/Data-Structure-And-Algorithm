package Stack;

import java.util.ArrayList;

public class Stack<T> {

    ArrayList<T> data = new ArrayList<>();

    /**
     * add item in the stack.
     * @param value the item that implemented.
     */
    public void push(T value){
        data.add(value);
    }

    /**
     * show and delete the last item in the stack.
     * @return the last item that add the stack.
     */
    public T pop(){
        return data.removeLast();

    }

    /**
     * show last item in the stack.
     * @return if Stack was empty return -1 else return last item in stack.
     */
    public T peek(){
        if (data.isEmpty()){
            throw new ArrayIndexOutOfBoundsException("Stack is empty");
        }
        return data.getLast();
    }

    /**
     * show that if stack is empty or not.
     * @return true if stack is empty
     */
    public boolean isEmpty(){

        return data.isEmpty();
    }

}
