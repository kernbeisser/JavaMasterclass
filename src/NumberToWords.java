/*
Converting Digits Into Words And Handling Edge Cases

Write a method called numberToWords with one int parameter named number.
The method should print out the passed number using words for the digits.
If the number is negative, print "Invalid Value".

To print the number as words, follow these steps:
    a) Extract the last digit of the given number using the remainder operator. 
    b) Convert the value of the digit found in Step 1 into a word. There are 10 possible values for that digit, 
       those being 0, 1, 2, 3, 4, 5, 6, 7, 8, 9. Print the corresponding word for each digit, e.g. print "Zero" 
       if the digit is 0, "One" if the digit is 1, and so on.
    c) Remove the last digit from the number.
    d) Repeat Steps 2 through 4 until the number is 0.


The logic above is correct, but in its current state, the words will be printed in reverse order. For example, 
if the number is 234, the logic above will produce the output "Four Three Two" instead of "Two Three Four". 
To overcome this problem, write a second method called reverse.
The method reverse should have one int parameter and return the reversed number (int). For example, 
if the number passed is 234, then the reversed number would be 432. The method  reverse should also 
reverse negative numbers.

Use the method reverse within the method numberToWords in order to print the words in the correct order.

Another thing to keep in mind is any reversed number with leading zeroes (e.g. the reversed number for 100 is 001). 
The logic above for the method numberToWords will print "One", but that is incorrect. It should print "One Zero Zero". 
To solve this problem, write a third method called getDigitCount. 

The method getDigitCount should have one int parameter called number and return the count of the digits in that number. 
If the number is negative, return -1 to indicate an invalid value.
For example, if the number has a value of 100, the method getDigitCount should return 3 since the number 100 has 
3 digits (1, 0, 0).

Example Input/Output - getDigitCount method
getDigitCount(0); should return 1 since there is only 1 digit
getDigitCount(123); should return 3
getDigitCount(-12); should return -1 since the parameter is negative
getDigitCount(5200); should return 4 since there are 4 digits in the number
Example Input/Output - reverse method
reverse(-121); should  return -121
reverse(1212); should return  2121
reverse(1234); should return 4321
reverse(100); should return 1
Example Input/Output - numberToWords method
numberToWords(123); should print "One Two Three".
numberToWords(1010); should print "One Zero One Zero".
numberToWords(1000); should print "One Zero Zero Zero".
numberToWords(-12); should print "Invalid Value" since the parameter is negative.

HINT: Use a for loop to print zeroes after reversing the number. As seen in a previous example, 100 reversed becomes 
1, but the method numberToWords should print "One Zero Zero". To get the number of zeroes, check the difference between 
the digit count from the original number and the reversed number. 
NOTE: When printing words, each word can be in its own line. For example, numberToWords(123); can be:
One
Two
Three
They don't have to be separated by a space.
NOTE: The methods numberToWords, getDigitCount, reverse should be defined as public static like we have been doing so 
far in the course. 
NOTE: In total, you have to write 3 methods.
NOTE: Do not add a main method to the solution code.
 */

import java.util.ArrayList;
import java.util.List;

public class NumberToWords {
    
    private static void numberToWords(int number) {
        
        if (number < 0) {
            System.out.println("Invalid Value");
            return;
        }

        int digit = 0;
        List<Integer> numbers = new ArrayList<>();

        while (number != 0) {
            digit = number % 10;
            numbers.add(digit);
            number /= 10;
        }

        String numberInWords = "";
        for (Integer idx : numbers.reversed()) {

            switch (idx) {
                case 0:
                    numberInWords += "Zero ";
                    break;
                case 1:
                    numberInWords += "One ";
                    break;
                case 2:
                    numberInWords += "Two ";
                    break;
                case 3:
                    numberInWords += "Three ";
                    break;
                case 4:
                    numberInWords += "Four ";
                    break;

                case 5:
                    numberInWords += "Five ";
                    break;
                case 6:
                    numberInWords += "Six ";
                    break;
                case 7:
                    numberInWords += "Seven ";
                    break;
                case 8:
                    numberInWords += "Eight ";
                    break;
                case 9:
                    numberInWords += "Nine ";
                    break;

                default:
                    break;
            }
        }

        System.out.println(numberInWords.trim());
    }

    public static int reverse(int number) {
        int reversed = 0;

        while (number != 0) {
            int lastDigit = number % 10;
            reversed = (reversed * 10) + lastDigit;
            number /= 10;
        }

        return reversed;
    }

    public static int getDigitCount(int number) {
        if (number < 0)
            return -1;
        if (number == 0)
            return 1;

        int count = 0;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

}