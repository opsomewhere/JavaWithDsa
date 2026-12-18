package ques.Strings;
class StringToInt{
    public boolean isDigit(char c){
        return c>='0' && c <= '9';
    }

    public int myAtoi(String s){
        int num = 0;
        int i =0;
        int sign = 1; // by default for +ve , -1 for -ve
        //1. ignore the white spaces
        while (i<s.length() && s.charAt(i)==' '){
            i=i+1;
        }
        //2.  assign the sign
        if (i<s.length()){
            if (s.charAt(i)== '-'){
                sign = -1;
                i = i+1;
            } else if (s.charAt(i) == '+') {
                i = i+1;
            }
        }
        //3. conversion
        while (i<s.length() && isDigit(s.charAt(i))){
            int digit = s.charAt(i)-'0';

            //4. agar wo int-Max valude se bahar jaaye to
            if(num == Integer.MAX_VALUE/10){
                if (sign ==1){
                    if (digit <= 7){
                        return Integer.MAX_VALUE;
                    } else if(sign == -1) {
                        if (digit >= 8){
                            return Integer.MIN_VALUE;
                        }
                    }
                }
            }

            if(num > Integer.MAX_VALUE/10){
                if (sign ==1){
                    return Integer.MAX_VALUE;
                }
                else if(sign == -1) {
                    return Integer.MIN_VALUE;
                }
            }
            num = num *10 +digit;
            i = i+1;
        }
        return sign*num;
    }
}
public class StringsToInt {
    static void main(String[] args) {
        StringToInt sti = new StringToInt();
        String s = "   -12345";
        System.out.println(sti.myAtoi(s)); // Output: -12345


        }
    }


