public class FirstLastDigitSum {
    // write code here
    public static int sumFirstAndLastDigit(int number) {
        
        if (number < 0) {
            return -1;
        }
        
        int reversed = 0;
        int tmp = number;

        while(number != 0){
          int remainder = number % 10;
          reversed = (reversed * 10) + remainder;
          number /= 10;
        }

        int firstDigit = reversed % 10;
        int lastDigit = tmp % 10;

        return (firstDigit + lastDigit);
    }
}