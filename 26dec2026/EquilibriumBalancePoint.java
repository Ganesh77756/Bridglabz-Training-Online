public class EquilibriumBalancePoint {
    public static void main(String[] args) {

        int[] weights = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;
        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < weights.length; i++) {
            totalSum += weights[i];
        }

        for (int i = 0; i < weights.length; i++) {

            int rightSum = totalSum - leftSum - weights[i];

            if (leftSum == rightSum) {
                System.out.println("Balance Point: Slot " + (i + 1)
                        + " (Weight: " + weights[i] + ")");
                found = true;
                break;
            }

            leftSum += weights[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}