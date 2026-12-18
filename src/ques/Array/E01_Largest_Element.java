package ques.Array;
import java.util.Arrays;

public class E01_Largest_Element {

    // BRUTE FORCE APPROACH
    static int largeNum_bruteForce(int[] arr) {
        Arrays.sort(arr);
        int k = arr[arr.length-1];
        return k;
    }

     // OPTIMAL APPROACH
    static int LargestNum(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static void main(String[] args) {
        // Given an array of integers nums, return the value of the largest in the array
        int[] nums = {3, 3, 6, 1};

        System.out.println(largeNum_bruteForce(nums));
        System.out.println(LargestNum(nums));



    }
}
