
import java.util.Scanner;

public class TransposeOfaMatrix {
    static void TransPose(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        for(int j=0; j<m;j++){
            for(int i=0; i<n; i++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void printMatrix(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        int[][] arr=new int[n][m];
        System.out.println("enter "+n*m+" element");

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("original matrix: ");
        printMatrix(arr);
        System.out.println("Transpose of Matrix is : ");
        TransPose(arr);
    }
}
