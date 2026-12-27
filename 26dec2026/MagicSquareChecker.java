public class MagicSquareChecker {
    public static void main(String[] args) {

        int[][] grid = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };

        int targetSum = 0;
        boolean isMagic = true;

        for (int j = 0; j < 3; j++) {
            targetSum += grid[0][j];
        }

        for (int i = 0; i < 3; i++) {
            int rowSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum += grid[i][j];
            }

            if (rowSum != targetSum) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {
            for (int j = 0; j < 3; j++) {
                int columnSum = 0;

                for (int i = 0; i < 3; i++) {
                    columnSum += grid[i][j];
                }

                if (columnSum != targetSum) {
                    isMagic = false;
                    break;
                }
            }
        }

        if (isMagic) {
            int diagonalSum1 = 0;
            int diagonalSum2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonalSum1 += grid[i][i];
                diagonalSum2 += grid[i][2 - i];
            }

            if (diagonalSum1 != targetSum || diagonalSum2 != targetSum) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + targetSum + ")");
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }
    }
}