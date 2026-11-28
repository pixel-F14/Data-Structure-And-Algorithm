package Stack;

import java.util.ArrayList;

public class Stack {

    ArrayList<Object> data = new ArrayList<>();

    public void push(Object value){
        data.add(value);
    }

    public Object pop(){
        return data.removeLast();

    }

    public Object peek(){

        return data.getLast();
    }

    public boolean isEmpty(){

        return data.isEmpty();
    }

}
