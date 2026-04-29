
import java.util.Scanner;

public class SpiralMatrix {
    static void sprialMatrix(int[][]arr, int r, int c){
        int topRow=0, bottomRow=r-1, leftcol=0, rightcol=c-1;
        int totalelement=0;
        while (totalelement<r*c) { 
            //topRow    leftcol->rightcol

            for(int j=leftcol; j<=rightcol && totalelement<r*c; j++){
                System.out.print(arr[topRow][j]+" ");
                totalelement++;
            }
            topRow++;
            //rightcol   topRow->bottomRow

            for(int i=topRow; i<=bottomRow && totalelement<r*c; i++){
                System.out.print(arr[i][rightcol]+" ");
                totalelement++;
            }
            rightcol--;
            //bottomRow   rightcol->leftcol
            for(int j=rightcol; j>=leftcol && totalelement<r*c; j--){
                System.out.print(arr[bottomRow][j]+" ");
                totalelement++;
            }
            bottomRow--;

            //leftcol    bottomRow->topRow

            for(int i=bottomRow; i>=topRow && totalelement<r*c; i--){
                System.out.print(arr[i][leftcol]+" ");
                totalelement++;
            }
            leftcol++;
        }

    }
    static void printArrays(int[][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int r;
        System.out.print("enter the number of row: ");
        r=sc.nextInt();

        int c;
        System.out.print("enter the number of column: ");
        c=sc.nextInt();

        int[][] arr=new int[r][c];
        System.out.println("enter "+r*c+" element");

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("original Matrix: ");
        printArrays(arr);

        System.out.println("spriarl order: ");
        sprialMatrix(arr,r,c);
    }
}
