package com.linklist;
import static com.linklist.LinkedList.head;
//import static com.linklist.LinkedList.tail;

public class CircularLL {

    // FIND AN LOOP/CYCLE IN LINKEDLIDT
    public boolean isCycle(){
        LinkedList.Node slow = head;
        LinkedList.Node fast = head;
        while( fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    // REMOVE A LOOP/CYCLE IN A LINKEDLIDT
    public void removeCycle(){
        LinkedList.Node slow = head;
        LinkedList.Node fast = head;
        while( fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                slow = head;
                while(slow == fast){
                    slow = slow.next;
                    fast = fast.next;
                    if(slow == fast){

                    }
                }
            }
        }
    }

     static
     void main(String[] args) {
         CircularLL CCL = new CircularLL();

        // FIND AN LOOP/CYCLE IN LINKEDLIDT
        LinkedList clist = new LinkedList();
        clist.addFirst(2);
        clist.addFirst(4);
        clist.addFirst(6);
        clist.addFirst(8);
        clist.addFirst(10);
        clist.tail.next = head;
        System.out.println(CCL.isCycle());
    }
}
