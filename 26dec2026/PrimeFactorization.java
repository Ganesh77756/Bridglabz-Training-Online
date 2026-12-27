import java.util.ArrayList;
import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int originalNumber = number;

        ArrayList<Integer> factors = new ArrayList<>();

        if (number > 0) {
            for (int divisor = 2; divisor <= number; divisor++) {

                while (number % divisor == 0) {
                    factors.add(divisor);
                    number = number / divisor;
                }
            }

            if (number > 1) {
                factors.add(number);
            }

            System.out.println("Prime Factors of " + originalNumber + ": " + factors);
        } else {
            System.out.println("Enter a positive integer");
        }
    }
}