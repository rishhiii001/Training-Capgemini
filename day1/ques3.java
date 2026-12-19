package day1;
 import java.util.Scanner;
public class ques3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        double rate = 0;

        if (zone == 'N') rate = 12;
        else if (zone == 'S') rate = 15;
        else if (zone == 'E') rate = 18;
        else if (zone == 'W') rate = 14;

        double base = weight * rate;
        double heavy = (weight > 50) ? base * 0.10 : 0;
        double hazard = hazardous.equalsIgnoreCase("Yes") ? 500 : 0;

        double total = base + heavy + hazard;

        if (priority.equalsIgnoreCase("Yes"))
            total *= 1.25;

        System.out.printf("Zone Base Charge : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavy);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazard);
        System.out.printf("Priority Total : Rs %.2f%n", total);

        sc.close();
    }

}
