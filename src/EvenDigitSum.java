public class EvenDigitSum {
    // write code here
    
    public static int getEvenDigitSum(int number){
        
         if (number < 0) {
            return -1;
        }
        int reversed = 0;
        int sumOfEven = 0;

        while(number != 0){
          int remainder = number % 10;
          if(remainder % 2 == 0){
            sumOfEven += remainder;
          }

          reversed = (reversed * 10) + remainder;
          number /= 10;
        }

        return sumOfEven;
    }
}