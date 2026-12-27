import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        boolean isNegative = number < 0;

        if (isNegative) {
            number = -number;
        }

        String numberText = Long.toString(number);
        int digitCount = numberText.length();

        int[] digits = new int[digitCount];

        for (int i = 0; i < digits.length; i++) {
            digits[i] = numberText.charAt(i) - '0';
        }

        int[] reversedDigits = new int[digitCount];

        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        int startIndex = 0;

        while (startIndex < reversedDigits.length - 1
                && reversedDigits[startIndex] == 0) {
            startIndex++;
        }

        System.out.print("Reversed Number: ");

        if (isNegative && number != 0) {
            System.out.print("-");
        }

        for (int i = startIndex; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }

        System.out.println();

        scanner.close();
    }
}