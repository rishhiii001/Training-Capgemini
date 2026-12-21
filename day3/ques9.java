package day3;

import java.util.Scanner;

public class ques9 {
    static String checkMode(char season, int temp){
        switch (season){
            case 'S':
            case 's':
            if(temp > 28){
                return "High Cool";
            }
            else if(temp >= 23){
                return "Eco Cool";
            }
            else{
                return "Fan only";
            }
        
        case 'W':
            case 'w':
            if(temp > 16){
                return "High Heat";
            }
            else if(temp >= 22){
                return "Eco Heat";
            }
            else{
                return "Fan only";
            }
            default:
            return "Invalid season";
    }
}
public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season : ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();


        String mode = checkMode(season, temp);

        System.out.println("Mode: " + mode);

        sc.close();
}
}