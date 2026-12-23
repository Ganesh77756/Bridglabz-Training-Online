public class DiagonalSumMatrix {
    public static void main(String[] args) {

        int[][] matrix = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (i == j) {
                    primarySum = primarySum + matrix[i][j];
                }

                if (i + j == 2) {
                    secondarySum = secondarySum + matrix[i][j];
                }
            }
        }

        System.out.println("Primary Diagonal : " + primarySum);
        System.out.println("Secondary Diagonal: " + secondarySum);
    }
}