package ques.Array;

public class M03Majority_element {

    //=====Brute force approach=====
    static int Majority_Element_Brute(int arr[]){
        int n = arr.length;
        for(int i=0;i<n;i++){
            int m = 0;
            for(int j=0;j<n;j++){
                if(arr[i] == arr[j]){
                    m++;
                }
            }
            if(m > (n/2)){
                return arr[i];
            }
        }

        return -1;
    }

    static void main(String[] args) {
        int[] nums = {2,2,2,2,1,1,1,2,2,1,1,1};
        System.out.println(Majority_Element_Brute(nums));

    }
}
