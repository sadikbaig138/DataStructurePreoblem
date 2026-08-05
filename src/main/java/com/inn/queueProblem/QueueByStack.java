package main.java.com.inn.queueProblem;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueByStack {

    Stack<Integer> inStack;
    Stack<Integer> outStack;

    QueueByStack(){
        inStack=new Stack<>();
        outStack=new Stack<>();

    }

    public void push(int x) {
        inStack.push(x);
    }

    public int pop() {
        moveIfNeeded();
        return outStack.pop();
    }

    private void moveIfNeeded() {
        if(outStack.empty()){
            while (!inStack.empty()){
                outStack.push(inStack.pop());
            }
        }
    }

    public int peek() {
        moveIfNeeded();
        return outStack.peek();
    }

    public boolean empty() {
        return (outStack.empty() && inStack.empty());
    }


    public static void main(String[] args){
        QueueByStack queue=new QueueByStack();
        queue.push(10);
        queue.push(20);
        queue.push(30);
        queue.push(40);
        queue.push(50);


        System.out.println("Peek"+queue.peek());

        System.out.println("pop="+queue.pop());
        System.out.println("pop="+queue.pop());
        System.out.println("pop="+queue.pop());
        System.out.println("pop="+queue.pop());

        System.out.println("Peek"+queue.peek());

    }
}
