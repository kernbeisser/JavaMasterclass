public class GreatestCommonDivisor {
    // write code here
    public static int getGreatestCommonDivisor(int number1, int number2){
        
         if (number1 < 10 || number2 < 10) {
            return -1;
        }

        while (number2 != 0) {
            int r = number1 % number2;
            number1 = number2;
            number2 = r;
        }
        return number1;
    }
}