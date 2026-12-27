import java.util.Scanner;

public class BMICalculatorUsing2DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int numberOfPersons = scanner.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Invalid number of persons.");
            scanner.close();
            return;
        }

        double[][] personData = new double[numberOfPersons][3];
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

            personData[i][0] = weight;
            personData[i][1] = height / 100;

            double bmi = personData[i][0]
                    / (personData[i][1] * personData[i][1]);

            personData[i][2] = bmi;

            if (bmi < 18.5) {
                bmiStatuses[i] = "Underweight";
            } else if (bmi < 25) {
                bmiStatuses[i] = "Normal";
            } else if (bmi < 30) {
                bmiStatuses[i] = "Overweight";
            } else {
                bmiStatuses[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report");

        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " meters");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + bmiStatuses[i]);
        }

        scanner.close();
    }
}