package ques.Array;

import java.util.Arrays;

public class M01TwoSum {

    // ===== BRUTE FORCE APPROACH =====
    static String twoSumExist_brute(int[] arr , int target){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j <n; j++) {
                if (arr[i]+arr[j] == target){
                    return "yes";
                }
            }

        }
        return "No";
    }

    // ===== OPTIMAL APPROACH =====
    // In this approach, we will first sort the array and will try to choose the numbers in a greedy way.

    static String twoSumExist_optimal(int[] arr, int target){
        int n = arr.length;
        Arrays.sort(arr);

        return "No";
    }


    static void main(String[] args) {
        // Two sum :Check if a pair with given sum exists in Array
        //  Return YES if there exist two numbers such that their sum is equal to the target. Otherwise, return NO.
        int[] arr = {2, 6, 5, 8, 11};
        int target = 14;
        String ans = twoSumExist_brute(arr,target);
        System.out.println(ans);
    }
}
