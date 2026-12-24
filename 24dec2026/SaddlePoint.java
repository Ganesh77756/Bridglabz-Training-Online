public class SaddlePoint {
    public static void main(String[] args) {
        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = arr.length;
        int m = arr[0].length;

        for (int i = 0; i < n; i++) {
            int min = arr[i][0];
            int col = 0;

            for (int j = 1; j < m; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            boolean isSaddle = true;

            for (int k = 0; k < n; k++) {
                if (arr[k][col] > min) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + min +
                        " at (Row " + (i + 1) +
                        ", Col " + (col + 1) + ")");
            }
        }
    }
}