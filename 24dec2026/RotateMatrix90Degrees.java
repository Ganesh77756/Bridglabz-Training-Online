public class RotateMatrix90Degrees {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = matrix.length;
        int m = matrix[0].length;

        int[][] temp = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                temp[i][j] = matrix[j][i];
            }
        }

        int i = 0;

        while (i < n) {
            int left = 0;
            int right = m - 1;

            while (left < right) {
                int swap = temp[i][left];
                temp[i][left] = temp[i][right];
                temp[i][right] = swap;

                left++;
                right--;
            }

            i++;
        }

        for (int x = 0; x < n; x++) {
            for (int j = 0; j < m; j++) {
                System.out.print(temp[x][j] + " ");
            }
            System.out.println();
        }
    }
}