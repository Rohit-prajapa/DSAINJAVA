import java.util.Scanner;

public class ReverseMatrix2 {
    static void reverseMatrix(int[][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=arr[0].length-1; j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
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
        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        int[][] arr=new int[n][m];
        System.out.println("enter"+n*m+" element");

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
       }
      System.out.println("Original Arrays is ");
      printArrays(arr);

      System.out.println();
      reverseMatrix(arr);
    }
}
