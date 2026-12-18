package ques.Strings;
import java.util.ArrayList;

public class M02MaxNestindDepthOfpara {

    static class maxDepthPara{
        public int maxDepth(String str) {
            int currentDepth = 0;
            int maxDepth = 0;

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (ch == '(') {
                    currentDepth++;
                    maxDepth = Math.max(maxDepth, currentDepth);
                } else if (ch == ')') {
                    currentDepth--;
                }
            }
            return maxDepth;
        }
    }
    static void main(String[] args) {
        String s = "(1+(2*3)+((8)/4))+1";
        maxDepthPara k = new maxDepthPara();
        System.out.println(k.maxDepth(s));
    }
}


