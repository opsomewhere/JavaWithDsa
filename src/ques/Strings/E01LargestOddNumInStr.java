package ques.Strings;

public class E01LargestOddNumInStr {

    public static String  largestOdd(String s){
        long maxOdd = 0;
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                long num = Long.parseLong(s.substring(i, j));
                if (num % 2 != 0 && num > maxOdd) {
                    maxOdd = num;
                    ans = String.valueOf(num);
                }
            }
        }
        return ans;
    }

    static void main(String[] args) {
        String num = "5043";
        String result = largestOdd(num);
        System.out.println("Largest odd number: " + result);

    }
}
