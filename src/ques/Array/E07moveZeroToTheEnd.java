package ques.Array;

public class E07moveZeroToTheEnd {
    // ======= BRUTE FORCE APPROACH ======
    // Sabse simple approach me ek extra (temporary) array use karte hain.
    // Maan lo array me X non-zero elements hain aur (N-X) zero elements hain.
    // Pehle saare non-zero elements ko original array se nikal kar temporary array me store kar lo.
    // Phir temporary array ke elements ko ek-ek karke original array ke starting ke X positions par copy kar do.
    // Ab original array ki bachi hui (N-X) positions ko 0 se fill kar do.
    // Is tarah saare non-zero elements apni relative order me aage aa jayenge
    // aur saare zeros array ke end me move ho jayenge.
    public static int[] moveZero(int[] arr){
        int[] temp = new int[arr.length];
         int index=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!= 0){
                temp[index] = arr[i];
                index++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
        return arr;
    }

    // ======= OPTIMAL APPRACH ======
    // 2 Pointer Approach (i, j)
    // j = array ke pehle 0 ki position par rahega.
    // Agar array me koi 0 nahi mila, to kuch karne ki zarurat nahi hai.
    // i = j + 1 se start hoga aur aage move karega.
    // Jab bhi i par koi non-zero element mile:
    // -> a[i] aur a[j] ko swap kar do.
    // -> Swap ke baad j par non-zero aa jayega,
    //    isliye j ko next position par badha do.
    // Is process se saare non-zero elements order maintain karte hue
    // aage aa jate hain aur saare 0 end me chale jate hain.

    public static void movezero_optimal(int[] nums){
        int j = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0){
                j = i;
                break;
            }
        }
        if(j == -1) return;
        for (int i = j+1; i < nums.length; i++) {
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
        for(int num :nums){
            System.out.print(num+ " ");
        }
        System.out.println(" ");
    }



    static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        // BRUTE FORCE APPRACH
        int[] result = moveZero(arr);
        System.out.print("Array after moving zeroes: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
        System.out.println();

        // optimal apprach
        movezero_optimal(arr);

    }


}


