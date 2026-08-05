package main.java.com.inn.stackProblem;

import java.util.*;

public class StackByQueue {

    Queue<Integer> queue;

    public StackByQueue() {
        queue=new LinkedList<>();
    }

    public void push(int x){
        queue.offer(x);
        var size=queue.size();
        for(int i=0;i<size-1;i++){
            queue.offer(queue.poll());
        }
    }

    public int pop(){
        if(queue.isEmpty()){
            return -1;
        }
        return queue.remove();
    }

    public boolean empty(){
         return queue.isEmpty();
    }

    public int top(){
        if(!queue.isEmpty()){
            return queue.peek();
        }else{
            return -1;
        }
    }

    public static void main(String[] args){
        StackByQueue stack=new StackByQueue();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack.top());

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.top());

    }
}
