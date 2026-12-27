import java.util.Scanner;

public class NumberArrayAnalysis {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive Even");
                } else {
                    System.out.println(numbers[i] + " is Positive Odd");
                }

            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");
            } else {
                System.out.println(numbers[i] + " is Zero");
            }
        }

        int firstNumber = numbers[0];
        int lastNumber = numbers[numbers.length - 1];

        if (firstNumber == lastNumber) {
            System.out.println("First and last elements are equal");
        } else if (firstNumber > lastNumber) {
            System.out.println("First element is greater");
        } else {
            System.out.println("Last element is greater");
        }

        scanner.close();
    }
}