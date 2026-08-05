package main.java.com.inn.queueProblem;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueByArray {

     int capacity;
     int arr[];
     int size;


    QueueByArray(int capacity){
        arr=new int[capacity];
        this.capacity=capacity;
        this.size=0;
    }

    boolean isEmpty(){
        return this.size == 0;
    }

    boolean isFull(){
        return this.size != this.capacity;
    }

    void push(int data){
        if(isFull()){
            arr[this.size++]=data;
        }else{
            System.out.println("Queue is full");
        }
    }

    int pop(){
        if(!isEmpty()){
            var temp=arr[0];
            for(int i=1;i<this.size;i++){
                arr[i-1]=arr[i];
            }
            this.size--;
            return temp;
        }else {
            System.out.println("Queue is Empty");
        }
        return -1;
    }

    int peek(){
        if(!isEmpty()){
           return this.arr[this.size-1];
        }else {
            return -1;
        }
    }

    public static void main(String[] args){
        QueueByArray queue=new QueueByArray(5);
        queue.push(10);
        queue.push(20);
        queue.push(30);
        queue.push(40);
        queue.push(50);
        queue.push(60);



        System.out.println(queue.pop());
        System.out.println(queue.pop());
        System.out.println(queue.pop());
        System.out.println(queue.pop());

        System.out.println("size"+queue.size);
        System.out.println("peek last"+queue.peek());


    }
}
