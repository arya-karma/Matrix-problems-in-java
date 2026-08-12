import java.util.Scanner;

public class Matrixmul{
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        

        int matrix[][] = new int[rows][cols];
        //int k[][] = new int[][];

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){

                matrix[i][j]=sc.nextInt();
            }}

        //display
        for(int i=0; i<rows; i++){
            for(int j = 0; j<cols; j++){

                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    sc.close();
    }

}