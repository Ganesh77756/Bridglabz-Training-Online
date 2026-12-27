import java.util.Scanner;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        if (number < 0) {
            number = -number;
        }

        long temporaryNumber = number;
        int digitCount = 0;

        if (temporaryNumber == 0) {
            digitCount = 1;
        } else {
            while (temporaryNumber > 0) {
                digitCount++;
                temporaryNumber = temporaryNumber / 10;
            }
        }

        int[] digits = new int[digitCount];

        temporaryNumber = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temporaryNumber % 10);
            temporaryNumber = temporaryNumber / 10;
        }

        int[] frequency = new int[10];

        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i];
            frequency[currentDigit]++;
        }

        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " appears " + frequency[i] + " time(s)");
            }
        }

        scanner.close();
    }
}