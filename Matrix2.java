//sum of the matrix
import java.util.Scanner;
public class Matrix2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int sum = 0;
        int a[][] = new int[rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                a[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){

                sum = sum+a[i][j];
            }
        }

        System.out.println("the sum of your matrix is: " +sum);

    }
    
}
