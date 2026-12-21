package day3;
import java.util.Scanner;

public class ques12 {

    static void calculate(int usage) {

        double charge;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        double levy = 0;
        double rebate = 0;

        if (usage > 60) {
            levy = charge * 0.12;
        }
        else if (usage < 15) {
            rebate = 100;
        }

        double total = charge + levy - rebate;

        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Levy: Rs " + levy);
        System.out.println("Total: Rs " + total);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int usage = sc.nextInt();

        calculate(usage);

        sc.close();
    }
}