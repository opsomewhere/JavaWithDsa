package ques.Array;

public class E08linearSearch {
    // appraoch
    // Given an array, traverse through the entire array.
    // For each element, check if the element is present in the array.
    // If the element is found, print the index of the element.
    // If the element is not found, print -1.

    static int search(int arr[], int num) {
        int n = arr.length;
        int i;
        for(i = 0; i < n; i++) {
            if(arr[i] == num)
                return i;
        }
        return -1;
    }

    static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int num = 4;
        int val = search(arr, num);
        System.out.println(val);

    }

}
