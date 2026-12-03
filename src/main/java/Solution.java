public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        //implement code here
        String newString = "";
        for (int i = 0; i < str.length(); i = i + 2) {
            String charAdded = str.substring(i, i + 1);
            if (charAdded.equals(" ") == false) {
                newString = newString + charAdded;
            }
            
        }
        return newString;
    }

    public int halvingSteps(int num) {
        //implement code here
        int count = 0;
        if (num <= 1) {
            count = 0;
    } else {
       while (num != 1) {
            num = num / 2;
            count++;
        }
    }
        return count;
    }

    public double factorial(int num) {
        //implement code here
        double result = num;
        if (num > 0) {
        for (int i = num - 1; i > 1; i--) {
            result *= i;
        }
    } else if (num == 0) {
        result = 1;
    } else {
        result = num;
    }
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        String resultant = "";
        int columns = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns + i; j++) {
                resultant = resultant + symbol;

            }
            resultant = resultant + "\n";
        }
        return resultant;
    }

}
