package day5;

public class ques5 {
    static void calculate(String Fragile, String Perishable, String Express, int distance){
        int score = 0;
        if(Fragile.equalsIgnoreCase("Yes")){
            score = score + 40;
        }
        if(Perishable.equalsIgnoreCase("Yes")){
            score = score + 50;
        }
         if(Express.equalsIgnoreCase("Yes")){
            score = score + 30;
        }

         if(distance > 200){
            score = score + 20;
        }
        System.out.println("Priority Score:" + score);
        if(score >= 80){
            System.out.println("Tier-1 Urgent");
        }
        else if(score >= 40){
            System.out.println("Tier-2 Fast");
        }
         else{
            System.out.println("Tier-3 Standard");
        }
    }
        public static void main(String[] args){
            calculate("Yes", "No", "Yes", 250);
        }
    }

