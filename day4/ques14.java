package day4;
import java.util.Scanner;

public class ques14 {

    static void calculate(int hour, int minute, int duration) {

        int total = hour * 60 + minute + duration;

        int days = total / 1440;
        int remaining = total % 1440;

        int newHour = remaining / 60;
        int newMinute = remaining % 60;

        System.out.println("Arrival Hour: " + newHour);
        System.out.println("Arrival Minute: " + newMinute);
        System.out.println("Days Ahead: " + days);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        calculate(hour, minute, duration);

        sc.close();
    }
}