import java.util.Scanner;

public class LargestSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        if (number < 0) {
            number = -number;
        }

        int maximumSize = 10;
        int[] digits = new int[maximumSize];
        int index = 0;

        if (number == 0) {
            digits[index] = 0;
            index++;
        }

        while (number > 0) {
            int digit = (int) (number % 10);

            if (index == maximumSize) {
                int[] temporaryArray = new int[maximumSize + 10];

                for (int i = 0; i < digits.length; i++) {
                    temporaryArray[i] = digits[i];
                }

                digits = temporaryArray;
                maximumSize = maximumSize + 10;
            }

            digits[index] = digit;
            index++;

            number = number / 10;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest Digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("Second Largest Distinct Digit does not exist.");
        } else {
            System.out.println("Second Largest Digit: " + secondLargest);
        }

        scanner.close();
    }
}