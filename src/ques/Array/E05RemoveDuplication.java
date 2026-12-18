package ques.Array;

import java.util.HashSet;

public class E05RemoveDuplication {
    // ====== BRUTE FORCE APPROACH =====
    static int removeDuplicate_brute(int[] nums){
        HashSet<Integer> seen = new HashSet<>();
        int index =0;
        for (int num : nums) {
            if(!seen.contains(num)){
                seen.add(num);
                nums[index] = num;
                index++;
            }
        }
        return index;
    }
    // ====== OPTIMAL APPROACH =====
    static int removeDuplicate_optimal(int[] nums){
         if(nums.length == 0) return 0;
         int i=0;
        for (int j = 1 ; j < nums.length ; j++) {
            if(nums[j] != nums[i]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }

    static void main(String[] args) {

//========= Remove Duplicates in-place from Sorted Array =========
//        Input: arr[]=[1,1,2,2,2,3,3]
//        Output: [1,2,3,_,_,_,_]

        int[] nums = {0,0,1,1,1,2,2,3,3,4};

//        int k = removeDuplicate_brute(nums);
        int k = removeDuplicate_optimal(nums);

        System.out.println("Unique count = " + k);
        System.out.print("Array after removing duplicates: ");
        for (int x = 0; x < k; x++) {
            System.out.print(nums[x] + " ");
        }

    }
}
