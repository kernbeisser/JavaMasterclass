public class NumberPalindrome {
    // write code here
     public static boolean isPalindrome(int number){

        int palindrome = 0;
        int tmp = number;

        while(number != 0){
          int remainder = number % 10;
          palindrome = (palindrome * 10) + remainder;
          number /= 10;
        }

        if (tmp == palindrome) {
            return true;
        }

        return false;
    }
}