package com.Stacks_Queues;

import java.util.ArrayList;

public class Lstacks {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = next;
        }
    }

    static class stack{
        static Node head = null;
        public static boolean isEmpty(){
            return head == null;
        }
        //push
        public static void push(int data){
            Node newNord = new Node(data);
            if(isEmpty()){
                head = newNord;
            }
            newNord.next = head;
            head = newNord;
        }

        // pop
        public  static int pop(int data){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        //peek
        public  static int peek(){
            if(isEmpty()){
                return -1;
            }
            int peek = head.data;
            return peek;
        }
    }

    static void main(String[] args) {
        AStacks.stack s = new AStacks.stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }

    }
}
