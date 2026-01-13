public class LargestPrime {
    // write code here
    
      public static int getLargestPrime(int number) {
        if (number <= 1) {
            return -1;
        }

        int temp = number;
        for (int i = 2; i * i <= temp; i++) {
            while (temp % i == 0 && temp != i) {
                temp /= i;
            }
        }
        return temp;
    }
}