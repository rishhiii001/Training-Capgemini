package day1;

import java.util.Scanner;

public class ques4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int h = sc.nextInt();
        int m = sc.nextInt();

        double minuteAngle = m * 6;
        double hourAngle = (h % 12) * 30 + m * 0.5;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Angle: %.1f%n", angle);

        sc.close();
    }
}

