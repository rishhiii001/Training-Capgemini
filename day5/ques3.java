package day5;

public class ques3 {

    static void findSaddle(int[][] a) {

        for (int i = 0; i < 3; i++) {

            int min = a[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            boolean found = true;

            for (int k = 0; k < 3; k++) {
                if (a[k][col] > min) {
                    found = false;
                    break;
                }
            }

            if (found) {
                System.out.println("Saddle Point: " + min);
                return;
            }
        }

        System.out.println("No Saddle Point");
    }

    public static void main(String[] args) {

        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        findSaddle(a);
    }
}