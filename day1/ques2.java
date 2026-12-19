package day1;
import java.util.Scanner;

public class ques2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};

        if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0))
            days[1] = 29;

        d++;

        if (d > days[m - 1]) {
            d = 1;
            m++;
        }

        if (m > 12) {
            m = 1;
            y++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", d, m, y);

        sc.close();
    }
}