package com.Stacks_Queues;
import java.util.Stack;

public class S01_RevStrStack {
    public static String ReversString(String str ){
        Stack<Character> s = new Stack<>();
        int idx =0;
        while(idx < str.length()){
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while (!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString();

    }

    static void main(String[] args) {
        String str = "abc";
        String result = ReversString(str);
        System.out.println(result);

    }
}
