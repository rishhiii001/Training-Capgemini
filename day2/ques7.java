package day2;
import java.util.Scanner;

public class ques7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double rate = 0;

        if (room == 'S')
            rate = 2500;
        else if (room == 'D')
            rate = 4000;
        else if (room == 'U')
            rate = 7000;

        if (peak.equalsIgnoreCase("Yes"))
            rate = rate + (rate * 25 / 100);

        if (weekend.equalsIgnoreCase("Yes"))
            rate += 500;

        if (breakfast.equalsIgnoreCase("Yes"))
            rate += 350;

        System.out.printf("Nightly Rate: Rs %.2f%n", rate);
        System.out.printf("3-Night Total: Rs %.2f%n", rate * nights);

        sc.close();
    }
}