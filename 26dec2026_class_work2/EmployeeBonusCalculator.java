import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfEmployees = 10;

        double[] salaries = new double[numberOfEmployees];
        int[] yearsOfService = new int[numberOfEmployees];
        double[] bonuses = new double[numberOfEmployees];
        double[] newSalaries = new double[numberOfEmployees];

        double totalOldSalary = 0;
        double totalBonus = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Enter details for Employee " + (i + 1));

            System.out.print("Enter salary: ");
            double salary = scanner.nextDouble();

            if (salary <= 0) {
                System.out.println("Invalid salary. Enter again.");
                i--;
                continue;
            }

            System.out.print("Enter years of service: ");
            int service = scanner.nextInt();

            if (service < 0) {
                System.out.println("Invalid service years. Enter again.");
                i--;
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = service;

            double bonusPercentage;

            if (yearsOfService[i] > 5) {
                bonusPercentage = 5;
            } else {
                bonusPercentage = 2;
            }

            bonuses[i] = salaries[i] * bonusPercentage / 100;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalOldSalary += salaries[i];
            totalBonus += bonuses[i];
            totalNewSalary += newSalaries[i];
        }

        System.out.println("\nEmployee Bonus Details");

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + salaries[i]);
            System.out.println("Bonus: " + bonuses[i]);
            System.out.println("New Salary: " + newSalaries[i]);
        }

        System.out.println("\nTotal Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}