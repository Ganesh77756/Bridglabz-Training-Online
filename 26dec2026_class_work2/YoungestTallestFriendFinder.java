import java.util.Scanner;

public class YoungestTallestFriendFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            int age = scanner.nextInt();

            if (age <= 0) {
                System.out.println("Invalid age. Enter again.");
                i--;
                continue;
            }

            System.out.print("Enter height of " + names[i] + " in cm: ");
            double height = scanner.nextDouble();

            if (height <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("\nYoungest Friend: " + names[youngestIndex]);
        System.out.println("Age: " + ages[youngestIndex]);

        System.out.println("\nTallest Friend: " + names[tallestIndex]);
        System.out.println("Height: " + heights[tallestIndex] + " cm");

        scanner.close();
    }
}