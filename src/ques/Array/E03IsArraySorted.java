package ques.Array;

public class E03IsArraySorted {
    // =====BRUTE FORCE=====
    public static boolean isArraySorted_brute(int[] arr) {
        int n = arr.length;
        if (n ==1 | n ==0) {
            return false;
        }
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[i])
                    return false;
            }
        }
        return true;
    }

    //=====OPTIMAL APPROACH=====
    public static boolean isArraySorted(int[] arr) {
        int n = arr.length;
        if (n ==1 | n ==0) {
            return false;
        }
        boolean flag = true;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i-1]) {
                flag = false;
            }
        }
        return flag;
    }

    static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(isArraySorted(arr));
        System.out.println(isArraySorted_brute(arr));
    }

}
