public class NumberToWords2 {

    public static void numberToWords(int number) {
        if (number < 0) {
            System.out.println("Invalid Value");
            return;
        }

        int reversed = reverse(number);
        int originalDigitCount = getDigitCount(number);
        int reversedDigitCount = getDigitCount(reversed);

        int digit = 1024;

        String numberInWords = "";
        while (digit != 0) {
            digit = reversed % 10;
            switch (digit) {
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
            reversed /= 10;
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
