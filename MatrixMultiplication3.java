
import java.util.Scanner;

public class MatrixMultiplication3 {
    static void MatrixMultiplication(int[][] arr, int[][] brr){
        int n=arr.length;
        int m=brr[0].length;
        int p=arr[0].length;

       if(arr[0].length != brr.length){
      System.out.println("multiplication not possible ");
        return;
}
        int[][] crr=new int[n][m];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                for(int k=0; k<arr[0].length; k++ ){
                    crr[i][j]+=arr[i][k]*brr[k][j];
                }
            }
        }
        printArrays(crr);
    }
    static void printArrays(int[][] arr){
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
        int r1;
        System.out.println("enter the number of row of 1st matrix ");
        r1=sc.nextInt();

        int c1;
        System.out.println("enter the number of column in 1st matrix ");
        c1=sc.nextInt();

        int r2;
        System.out.println("enter the number of roe in 2nd matrix");
        r2=sc.nextInt();

        int c2;
        System.out.println("enter the column of 2nd matrx: ");
        c2=sc.nextInt();

        int[][] arr=new int[r1][c1];
        int[][] brr=new int[r2][c2];

        System.out.println("enter 1st matrix element ");
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println("enter the 2nd matrix element");
         for(int i=0; i<brr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                brr[i][j]=sc.nextInt();
            }
        }
        System.out.println("matrix 1 is: ");
        printArrays(arr);
        System.out.println("mayrix 2 is : ");
        printArrays(brr);

        System.out.println("Matrix 3rd is ");

        MatrixMultiplication(arr,brr);

    }
}
