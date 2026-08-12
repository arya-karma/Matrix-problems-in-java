
import java.util.Scanner;
public class Matrix5 {
    //sum of the matrix


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int n ;
        
        int a[][] = new int[rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                a[i][j] = sc.nextInt();
            }
        }

          int sum = 0;
           
        for (int i = 0; i < n; i++) {
            sum = sum + a[i][i];
            }

        System.out.println(sum);

        System.out.println("the sum of your matrix is: " +sum);

    }
    
}


