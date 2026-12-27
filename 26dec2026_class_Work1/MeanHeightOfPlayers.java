import java.util.Scanner;

public class MeanHeightOfPlayers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] heights = new double[11];

        double sum = 0.0;

        System.out.println("Enter heights of 11 players in cm:");

        for (int i = 0; i < heights.length; i++) {
            heights[i] = scanner.nextDouble();

            if (heights[i] <= 0) {
                System.out.println("Invalid height");
                scanner.close();
                return;
            }

            sum = sum + heights[i];
        }

        double mean = sum / heights.length;

        System.out.println("Total Height: " + sum);
        System.out.println("Mean Height: " + mean + " cm");

        scanner.close();
    }
}