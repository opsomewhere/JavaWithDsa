package com.Hashing;

import java.util.*;

class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 120);
        map.put("China", 150);
        map.put("Usa", 30);
        System.out.println(map);

        // Update the value
        map.put("India", 140);
        System.out.println(map);

        // search
        if(map.containsKey("India")) {
            System.out.println(map.get("India"));
        }
    }
}
