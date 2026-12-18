package com.Hashing;
import java.util.HashSet;
import java.util.Iterator;

public class Hasing {
    static void main(String[] args) {
        // creating set
        HashSet<Integer> set = new HashSet<>();

        //Inserting/addi
        set.add(1);
        set.add(2);
        set.add(3);

        //Search - Cointains
        if(set.contains(1)) {
            System.out.println("Yes");
        }

        //Delete
        set.remove(1);
        if(!set.contains(1)) {
            System.out.println("does not cointain 1");
        }

        // Size of Set
        System.out.println("Size of List is :" + set.size());

        // print all element of set
        System.out.println(set);

        //Iterator
        Iterator itr = set.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
