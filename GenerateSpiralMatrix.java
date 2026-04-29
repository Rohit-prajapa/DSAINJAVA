
import java.util.Scanner;

public class GenerateSpiralMatrix {
    static int[][] GenerateSpiralMatrix(int n){
        int[][] arr=new int[n][n];
         int topRow=0, bottomRow=n-1, leftcol=0, rightcol=n-1;
        int curr=1;
        while (curr<=n*n) { 
            //topRow    leftcol->rightcol

            for(int j=leftcol; j<=rightcol && curr<=n*n; j++){
                arr[topRow][j]=curr;
                curr++;
            }
            topRow++;
            //rightcol   topRow->bottomRow

            for(int i=topRow; i<=bottomRow && curr<=n*n; i++){
                arr[i][rightcol]=curr;
                curr++;
            }
            rightcol--;
            //bottomRow   rightcol->leftcol
            for(int j=rightcol; j>=leftcol && curr<=n*n; j--){
                arr[bottomRow][j]=curr;
                curr++;
            }
            bottomRow--;

            //leftcol    bottomRow->topRow

            for(int i=bottomRow; i>=topRow && curr<=n*n; i--){
                arr[i][leftcol]=curr;
                curr++;
            }
            leftcol++;
        }
        return arr;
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
        int n;
        System.out.println("enter the value of n: ");
        n=sc.nextInt();

        int[][]arr=GenerateSpiralMatrix(n);
          printArrays(arr);
    }
}
