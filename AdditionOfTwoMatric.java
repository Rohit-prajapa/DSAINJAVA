
import java.util.Scanner;

public class AdditionOfTwoMatric {
    static void sumofTwoMtrix(int[][] arr, int[][] brr){
        int n=arr.length;
        int m=arr[0].length;
        int[][] crr=new int[n][m];

        if(n!=m){
            System.out.println("addition are not possible");
            return;
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                crr[i][j]=arr[i][j]+brr[i][j];
            }
        }
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<m; j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }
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

        int n;
        System.out.println("enter the number of row:");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column: ");
        m=sc.nextInt();

        int[][] arr=new int[n][m];
        
        System.out.println("enter 1st Matric element"+n*m+" ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        int[][] brr=new int[n][m];

        System.out.println("enter 2nd Arrays element"+n*m+" ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                brr[i][j]=sc.nextInt();
            }
        }

        printArrays(arr);

        System.out.println();

        printArrays(brr);

        System.out.println();
        sumofTwoMtrix(arr,brr);
        
    }
}
