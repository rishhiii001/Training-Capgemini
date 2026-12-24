package day5;

public class ques2 {

    static void rotate(int[][] a) {

        // Transpose
        for (int i = 0; i < 3; i++) {
            for (int j = i; j < 3; j++) {
                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        }

        // Reverse each row
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 1; j++) {
                int temp = a[i][j];
                a[i][j] = a[i][2-j];
                a[i][2-j] = temp;
            }
        }

        // Print matrix
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        rotate(a);
    }
}