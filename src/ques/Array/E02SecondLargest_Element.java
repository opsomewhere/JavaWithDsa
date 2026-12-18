package ques.Array;

import java.util.Arrays;


public class E02SecondLargest_Element {

    // BRUTE FORCE APPROACH - not suitable for repetating number
    static void SecondLargest_brute(int[] arr){
        int n = arr.length;
        if (n == 0 || n == 1) {
            System.out.println(-1 + " " + -1);  // Print -1 for both second smallest and second largest
            return;
        }
        Arrays.sort(arr);
        int largest2nd = arr[arr.length-2];
        int smallest2nd = arr[1];
        System.out.println(largest2nd + " " + smallest2nd);
    }

    // OPTIMAL APROACH
    static void SecondLargest_optimal(int[] arr){
        int n = arr.length;
        if (n == 0 || n == 1) {
            System.out.println(-1 + " " + -1);
            return;
        }
        int firstLargest = 0;
        int secondLargest = 0;
        int firstSmallest = Integer.MAX_VALUE;
        int secondSmallest =Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if(arr[i]>firstLargest){
                secondLargest = firstLargest;
                firstLargest = arr[i];

            } else if(arr[i] > secondLargest && arr[i] != firstLargest){
                secondLargest = arr[i];
            }

            if(arr[i]<firstSmallest){
                secondSmallest = firstSmallest;
                firstSmallest = arr[i];
            } else if(arr[i]<secondSmallest && arr[i] != secondSmallest){
                secondSmallest = arr[i];
            }

            }
        System.out.println(secondSmallest + " " +secondLargest);
        }

    static void main(String[] args) {
        //  Problem Statement: Given an array, find the second smallest and second largest element in the array.
        //  Print ‘-1’ in the event that either of them doesn’t exist.
        int[] nums = {1, 2, 4, 6, 7, 5};
        SecondLargest_optimal(nums);



    }
    }
