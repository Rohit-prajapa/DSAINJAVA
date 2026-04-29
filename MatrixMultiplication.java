import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n;
        System.out.println("enter the number of row in 1 matrix");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column in 1 matrix:");
        m=sc.nextInt();

        int[][] arr= new int[n][m];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.println(arr[i][j]+" ");
            }
            System.out.println();
        }

        int p;
        System.out.println("enter the number of elment in amatrix 2");
        p=sc.nextInt();

        int q;
        System.out.println("enter the number of column in matrix 2:");
        q=sc.nextInt();

          if(m != p){
            System.out.println("Matrix multiplication not possible!");
            return;
        }
        int brr[][]= new int[p][q];
        for(int i=0; i<brr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                brr[i][j]=sc.nextInt();
            }
        }
        System.out.println();

        for(int i=0; i<brr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                System.out.print(brr[i][j]+" ");
            }
            System.out.println();
        }
        int crr[][]=new int[n][q];
        for(int i=0; i<n; i++){
            for(int j=0; j<q; j++){
                for(int k=0; k<m; k++){
                    crr[i][j]+=arr[i][k]*brr[k][j];
                }
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<q; j++){
                System.out.print(crr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
