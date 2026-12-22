package day4;
import java.util.Scanner;

public class ques13 {

    static void calculate(int paid, int fare) {

        int change = paid - fare;

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }

            change = change % notes[i];
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int paid = sc.nextInt();
        int fare = sc.nextInt();

        calculate(paid, fare);

        sc.close();
    }
}