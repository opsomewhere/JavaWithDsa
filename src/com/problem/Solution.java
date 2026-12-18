package com.problem;
import java.util.*;


public class Solution {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = sc.nextInt();
        for(int i = 0; i<n; i++ ){
            double s=0;
            for(int j = 0; i<i; i++ ){
                double q = (a+Math.pow(2,i)+b);
                s = s+q;
            }
            System.out.println(s);
        }

    }
}
