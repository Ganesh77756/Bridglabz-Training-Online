import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int numberOfPersons = scanner.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Invalid number of persons.");
            scanner.close();
            return;
        }

        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmiValues = new double[numberOfPersons];
        String[] bmiStatuses = new String[numberOfPersons];

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            double weight = scanner.nextDouble();

            if (weight <= 0) {
                System.out.println("Invalid weight. Enter again.");
                i--;
                continue;
            }

            System.out.print("Enter height in cm: ");
            double height = scanner.nextDouble();

            if (height <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
                continue;
            }

            weights[i] = weight;
            heights[i] = height / 100;

            bmiValues[i] = weights[i] / (heights[i] * heights[i]);

            if (bmiValues[i] < 18.5) {
                bmiStatuses[i] = "Underweight";
            } else if (bmiValues[i] < 25) {
                bmiStatuses[i] = "Normal";
            } else if (bmiValues[i] < 30) {
                bmiStatuses[i] = "Overweight";
            } else {
                bmiStatuses[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Weight: " + weights[i] + " kg");
            System.out.println("Height: " + (heights[i] * 100) + " cm");
            System.out.printf("BMI: %.2f%n", bmiValues[i]);
            System.out.println("Status: " + bmiStatuses[i]);
        }

        scanner.close();
    }
}