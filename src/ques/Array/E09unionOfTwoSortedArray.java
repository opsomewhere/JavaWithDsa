package ques.Array;

import java.util.*;

public class E09unionOfTwoSortedArray {
    // ====== APPRACH USING SET ======
    public List<Integer> findUnion(int[] arr1, int[] arr2) {
        Set<Integer> st = new TreeSet<>();
        for (int num : arr1) {
            st.add(num);
        }
        for (int num : arr2) {
            st.add(num);
        }
        return new ArrayList<>(st);
    }

    // ======= APPROACH USING MAP ======
    public List<Integer> FindUnion(int[] arr1, int[] arr2, int n, int m) {
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        for (int i = 0; i < n; i++)
            freq.put(arr1[i], freq.getOrDefault(arr1[i], 0) + 1);
        for (int i = 0; i < m; i++)
            freq.put(arr2[i], freq.getOrDefault(arr2[i], 0) + 1);
        List<Integer> Union = new ArrayList<>();
        for (int key : freq.keySet())
            Union.add(key);
        return Union;
    }

    // ======= OPTIMAL APPROACH - TWO POINTER ======
    public List<Integer> findUnion(int[] arr1, int[] arr2, int n, int m) {
        List<Integer> Union = new ArrayList<>();
        int i = 0, j = 0;
        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
                    Union.add(arr1[i]);
                i++;
            }
            else if (arr2[j] < arr1[i]) {
                if (Union.isEmpty() || Union.get(Union.size() - 1) != arr2[j])
                    Union.add(arr2[j]);
                j++;
            }
            else {
                if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
                    Union.add(arr1[i]);
                i++;
                j++;
            }
        }
        while (i < n) {
            if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
                Union.add(arr1[i]);
            i++;
        }
        while (j < m) {
            if (Union.isEmpty() || Union.get(Union.size() - 1) != arr2[j])
                Union.add(arr2[j]);
            j++;
        }
        return Union;
    }

    static void main(String[] args) {
        // approach 1 using set
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        E09unionOfTwoSortedArray obj = new E09unionOfTwoSortedArray();
        List<Integer> result = obj.findUnion(arr1, arr2);
        System.out.print("Union of arr1 and arr2 is: ");
        for (int val : result) {
            System.out.print(val + " ");
        }

        System.out.println("======= NEW APPRACH =======");
        // APPRACH USING MAP
        int n = 10;
        int m = 7;
        int[] arr10 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr20 = {2, 3, 4, 4, 5, 11, 12};
        // Call FindUnion method
        List<Integer> Union = obj.FindUnion(arr10, arr20, n, m);
        // Print output message
        System.out.println("Union of arr1 and arr2 is ");
        // Print all elements of union
        for (int val : Union)
            System.out.print(val + " ");

        System.out.println("======= NEW APPRACH =======");
        int[] arr100 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr200 = {2, 3, 4, 4, 5, 11, 12};
        int n1 = arr1.length, m1 = arr2.length;

        List<Integer> result1 = obj.findUnion(arr100, arr200, n1, m1);

        System.out.print("Union of arr1 and arr2 is: ");
        for (int val : result1) System.out.print(val + " ");

    }



}