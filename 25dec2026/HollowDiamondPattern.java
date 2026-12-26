import java.util.Scanner;

public class HollowDiamondPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int halfHeight = sc.nextInt();

        for (int i = 1; i <= halfHeight; i++) {

            for (int j = 1; j <= halfHeight - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * i - 1; j++) {

                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        for (int i = halfHeight - 1; i >= 1; i--) {

            for (int j = 1; j <= halfHeight - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * i - 1; j++) {

                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}