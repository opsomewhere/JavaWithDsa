package ques.Array;

class E04leftRotateArrayByOne {
    // ====== BRUTE FORCE APPROACH =====
    // Create a dummy array of the same length as the original array.
    // Shift all elements in the original array toward the left, copying them into the dummy array.
    // After shifting, place the value of the 0th index of the original array into the last element of the dummy array.
    // Finally, print the dummy array which now contains the left-shifted elements with the 0th element moved to the last position.
    static void letRotateOne_brute(int[] arr ){
        int n = arr.length;
        int[] temp = new int[n];
        for (int i = 1; i < n; i++) {
            temp[i-1] = arr[i];
        }
        temp[n-1] = arr[0];
        for (int i = 0; i < n; i++) {
            System.out.println(temp[i]+" ");
        }
        System.out.println();
    }


    // ====== OPTIMAL APPROACH ======
    // Store the value of the first element of the array in a temporary variable.
    // Iterate through the array starting from the second element.
    // Shift each element one position to the left by assigning the current element to the position of its predecessor.
    // After completing the iteration, place the value from the temporary variable into the last position of the array.
    static void letRotateOne_optimal(int[] nums) {
        // Store the first element in a temporary variable
        int temp = nums[0];
        for (int i = 1; i < nums.length; i++) {
            nums[i - 1] = nums[i];
        }
        nums[nums.length - 1] = temp;

        // Print all the nums
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]+" ");
        }
        System.out.println();
    }



}
 class Soluntion{
     public static void main(String[] args) {
         int[] arr = {1, 2, 3, 4, 5};  // Original array
         E04leftRotateArrayByOne.letRotateOne_brute(arr);
         E04leftRotateArrayByOne.letRotateOne_optimal(arr);

     }
 }




