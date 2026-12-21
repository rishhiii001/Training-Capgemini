package day3;
import java.util.Scanner;

public class ques10 {
    static void checkPermission(int code){
       String view = (code & 1) != 0 ? "Yes" : "No";
       String edit = (code & 2) != 0 ? "Yes" : "No";
       String delete = (code & 4) != 0 ? "Yes" : "No";

      System.out.println("Code " + code +
                " -> View: " + view +
                " | Edit: " + edit +
                " | Delete: " + delete);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        checkPermission(code);

         sc.close();
    }
}