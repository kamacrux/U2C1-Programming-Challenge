public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String newStr = "";
        for (int i = 0; i < str.length(); i+=2) {
            if (!str.substring(i,i+1).contains(" ")) {
               newStr += str.substring(i,i+1); 
            }
        }
        return newStr;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num>1) {
            count++;
            num/=2;
        }
        return count;
    }

    public double factorial(int num) {
        double numDouble = num;
        for (int i = num-1; i > 1; i--) {
            numDouble*=i;
        }
        if (num==0) {
            numDouble = 1;
        }
        return numDouble;
    }

    public String rightTriangle(int rows, String symbol) {
        String symbolTriangle = "";
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                symbolTriangle+=symbol;
            }
            symbolTriangle+="\n";
        }
        return symbolTriangle;
    }

}
