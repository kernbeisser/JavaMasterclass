import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // NumberToWords.getDigitCount(0);
        // NumberToWords.getDigitCount(123);
        // NumberToWords.getDigitCount(-12);
        // NumberToWords.getDigitCount(5200);

        // NumberToWords.reverse(-121);
        // NumberToWords.reverse(1212);
        // NumberToWords.reverse(1234);
        // NumberToWords.reverse(100);

        // NumberToWords2.numberToWords(123);
        // NumberToWords2.numberToWords(1010);
        // NumberToWords2.numberToWords(1000);
        // NumberToWords2.numberToWords(-12);

        getNumberInWords(123);
        getNumberInWords(1010);
        getNumberInWords(1000);
        getNumberInWords(-12);
    }

    private static void getNumberInWords(int number) {
        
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

    private static void testSumOfOddRange() {
        System.out.println(SumOddRange.sumOdd(1, 100)); // → should return 2500
        System.out.println(SumOddRange.sumOdd(-1, 100)); // → should return -1
        System.out.println(SumOddRange.sumOdd(100, 100)); // → should return 0
        System.out.println(SumOddRange.sumOdd(13, 13)); // → should return 13 (This set contains one number, 13, and it
                                                        // is odd)
        System.out.println(SumOddRange.sumOdd(100, -100)); // → should return -1
        System.out.println(SumOddRange.sumOdd(100, 1000)); // → should return
    }

    private static void testNumberOfDays() {
        System.out.println(NumberOfDaysInMonth.isLeapYear(1900));

        System.out.println(NumberOfDaysInMonth.getDaysInMonth(1, 2026));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(2, 2026));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(2, 2020));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(2, 1900));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(1, 2020));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(2, 2020));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(2, 2018));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(-1, 2020));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(1, -2020));
        System.out.println(NumberOfDaysInMonth.getDaysInMonth(1, 10000));
    }

    private static void testLeapYear() {
        System.out.println(NumberOfDaysInMonth.isLeapYear(-1600));
        System.out.println(NumberOfDaysInMonth.isLeapYear(1600));
        System.out.println(NumberOfDaysInMonth.isLeapYear(2017));
        System.out.println(NumberOfDaysInMonth.isLeapYear(2000));
    }

    private static void testNumberInWord() {
        for (int i = -9; i < 25; i++) {
            NumberInWord.printNumberInWord(i);
        }
    }

    private static void testWall() {
        Wall wall = new Wall(5, 4);
        System.out.println("area= " + wall.getArea());

        wall.setHeight(-1.5);
        System.out.println("width= " + wall.getWidth());
        System.out.println("height= " + wall.getHeight());
        System.out.println("area= " + wall.getArea());
    }

    private static void testPoint() {
        Point first = new Point(6, 5);
        Point second = new Point(3, 1);
        System.out.println("distance(0,0)= " + first.distance());
        System.out.println("distance(second)= " + first.distance(second));
        System.out.println("distance(2,2)= " + first.distance(2, 2));
        Point point = new Point();
        System.out.println("distance()= " + point.distance());
    }
}
