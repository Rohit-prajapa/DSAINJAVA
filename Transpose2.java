
import java.util.Scanner;

public class Transpose2 {

    static void TransposeMatrix(int[][] arr, int r, int c){

        for(int i=0; i<c; i++){
            for(int j=i; j<r; j++){

                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
    }
    static int[][] findTranspose(int[][] arr, int r, int c){
        int[][] ans=new int[c][r];
        for(int i=0; i<c; i++){  
            for(int j=0; j<r; j++){
                ans[i][j]=arr[j][i];
            }
        }
        return ans;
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
        System.out.println("enter the number of row: ");
        r=sc.nextInt();

        int c;
        System.out.println("enter the number of column: ");
        c=sc.nextInt();

        int[][] arr=new int[r][c];
        System.out.println("enter "+r*c+" element");

        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("original Arrays is : ");
        printArrays(arr);
        System.out.println("final Arrays is : ");
    //     int[][] ans= findTranspose(arr,r,c);
    //    printArrays(ans);
      TransposeMatrix(arr, r, c);
        printArrays(arr);
    }
}
