import java.util.Scanner;

public class LargestSecondLargestDigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        if (number < 0) {
            number = -number;
        }

        String numberText = Long.toString(number);
        int[] digits = new int[numberText.length()];

        for (int i = 0; i < numberText.length(); i++) {
            digits[i] = numberText.charAt(i) - '0';
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < digits.length; i++) {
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