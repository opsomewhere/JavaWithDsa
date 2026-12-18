package ques.Array;

import java.util.Arrays;

class E06leftRotateArrayByKthPlace {
    // ====== BRUTE FORCE APPROACH ======
    // 🔄 Right Rotation (k positions)
    // Last k elements temp me store karo (ye elements baad me starting me aayenge).
    // First n-k elements ko right me k positions shift karo (taaki starting me space ban jaye).
    // Temp wale k elements ko start me copy kar do (rotation complete).
    // 🔄 Left Rotation (k positions)
    //  First k elements temp me store karo (ye elements baad me end me jayenge).
    // Remaining n-k elements ko left me k positions shift karo (taaki end me space ban jaye).
    // Temp wale k elements ko end me copy kar do (rotation complete).
    public void rotateRight(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;

        k = k % n;

        // Store last k elements
        int[] temp = Arrays.copyOfRange(arr, n - k, n);

        // Shift the remaining elements to the right
        for (int i = n - k - 1; i >= 0; i--) {
            arr[i + k] = arr[i];
        }

        // Copy the stored elements to the front
        for (int i = 0; i < k; i++) {
            arr[i] = temp[i];
        }
    }
    public void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;

        k = k % n;

        // Store first k elements
        int[] temp = Arrays.copyOfRange(arr, 0, k);

        // Shift remaining elements to the left
        for (int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        // Copy stored elements to the end
        for (int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }
    }

    // ====== OPTIMAL APPROACH ======
    // Instead of simulating each rotation one by one, we can get the rotated array in-place by reversing specific parts of the array. This works because rotating is just rearranging sections of the array.
    // For Right Rotation by k steps:
    //     Reverse the entire array
    //     Reverse the first k elements
    //     Reverse the remaining n - k elements
    // For Left Rotation by k steps:
    //     Reverse the first k elements
    //     Reverse the remaining n - k elements
    //     Reverse the entire array
    // Normalize k by doing k = k % N
    // If direction is "right":
    //     Reverse the entire array
    //     Reverse the first k elements
    //     Reverse the rest (from k to end)
    // If direction is "left":
    //     Reverse the first k elements
    //     Reverse the rest (from k to end)
    //     Reverse the entire array

    // Function to reverse part of the array between given indices
    void reverseArray(int[] nums, int start, int end) {
        // Swap elements until start meets end
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    // Function to rotate array left or right by k steps
    public int[] rotateArray(int[] nums, int k, String direction) {
        // Get array length
        int n = nums.length;

        // Edge case: do nothing if array is empty or k is 0
        if (n == 0 || k == 0) return nums;

        // Normalize k if greater than n
        k = k % n;

        // If rotation is to the right
        if (direction.equals("right")) {
            // Step 1: reverse entire array
            reverseArray(nums, 0, n - 1);

            // Step 2: reverse first k elements
            reverseArray(nums, 0, k - 1);

            // Step 3: reverse remaining n-k elements
            reverseArray(nums, k, n - 1);
        }
        // If rotation is to the left
        else if (direction.equals("left")) {
            // Step 1: reverse first k elements
            reverseArray(nums, 0, k - 1);

            // Step 2: reverse remaining n-k elements
            reverseArray(nums, k, n - 1);

            // Step 3: reverse entire array
            reverseArray(nums, 0, n - 1);
        }

        // Return the rotated array
        return nums;
    }

}

class Main{
    static void main(String[] args) {
        E06leftRotateArrayByKthPlace sol = new E06leftRotateArrayByKthPlace();
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 2;

        sol.rotateRight(arr, k);
        System.out.println("Array after right rotation: " + Arrays.toString(arr));

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7};
        sol.rotateLeft(arr2, k);
        System.out.println("Array after left rotation: " + Arrays.toString(arr2));


        // ======= OPTIMAL APPROACH =====
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        String direction = "right";

        // Call rotateArray and store result
        int[] result = sol.rotateArray(nums, k, direction);

        // Print rotated array
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
