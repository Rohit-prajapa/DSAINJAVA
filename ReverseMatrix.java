
import java.util.Scanner;

public class ReverseMatrix {
    static void ReverseMatrix(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;

        for(int i=0; i<n; i++){
            for(int j=m-1; j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void printarr(int[][] arr){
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
        System.out.println("enter the number of column");
        m=sc.nextInt();

        int[][] arr=new int[n][m];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println("Original matrix is : ");
        printarr(arr);

        System.out.println("after revrese matrix: ");
        ReverseMatrix(arr);
    }
}
