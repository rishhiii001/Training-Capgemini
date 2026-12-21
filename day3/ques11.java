package day3;
import java.util.Scanner;

public class ques11 {

    static void calculate(int a, int b, int c) {

        double percentage = (a + b + c) / 3.0;
        double score = percentage / 10.0;

        String result;

        if (a < 40 || b < 40 || c < 40) {
            result = "Fail";
        }
        else if (score >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            result = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            result = "First Division";
        }
        else if (score >= 4.0) {
            result = "Pass";
        }
        else {
            result = "Fail";
        }

        System.out.printf( percentage + " " + score + " " + result );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        calculate(a, b, c);

        sc.close();
    }
}