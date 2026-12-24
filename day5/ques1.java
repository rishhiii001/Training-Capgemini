package day5;

public class ques1 {
    static void spiral(int[][] a){
        for(int j=0; j<3 ;j++){
            System.out.println(a[0][j] + " ");
        }
        for(int i=1; i<3 ;i++){
            System.out.println(a[i][2] + " ");
        }
        for(int j=1; j>=0 ;j--){
            System.out.println(a[2][j] + " ");
        }
        System.out.println(a[1][0] + " ");
        System.out.println(a[1][1]);
    }
        public static void main (String[] args){
            int [][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            };
             spiral(a);
           
        
        
    }
}
