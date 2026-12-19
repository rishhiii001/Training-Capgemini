package day2;
import java.util.Scanner;

public class ques6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b*b - 4*a*c;

        if (d > 0) {
            System.out.println("Two Real Roots");
            System.out.println((-b + Math.sqrt(d))/(2*a));
            System.out.println((-b - Math.sqrt(d))/(2*a));
        }
        else if (d == 0) {
            System.out.println("One Repeated Real Root");
            System.out.println(-b/(2*a));
        }
        else {
            System.out.println("Complex (No Real Roots)");
        }

        sc.close();
    }
}