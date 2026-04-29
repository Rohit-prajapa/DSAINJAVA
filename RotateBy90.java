
import java.util.Scanner;

public class RotateBy90 {
    static void reverseArray(int[][] arr,int r, int c){
        for(int i=0; i<r; i++){
            for(int j=c-1; j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void TransposeMatrix(int[][] arr, int r, int c){
        for(int i=0; i<c; i++){
            for(int j=i; j<r; j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        reverseArray(arr,r,c);
    }
    static void printArrays(int[][] arr, int r, int c){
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

        System.out.println("original Matrix : ");
        printArrays(arr,r,c);
        System.out.println("matrix after rotate 90 degree: ");
        TransposeMatrix(arr, r, c);
    }
}
