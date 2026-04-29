
import java.util.Scanner;

public class AdditionOftwomatrix2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n;
        System.out.println("enter the number of row: ");
        n=sc.nextInt();

        int m;
        System.out.println("enter the number of column:");
        m=sc.nextInt();

        int p;
        System.out.println("enter the number of row in matrix 2:");
        p=sc.nextInt();

        int q;
        System.out.println("enter the number of column in matix 2");
        q=sc.nextInt();

        int [][] arr=new int[n][m];
        int [][] brr=new int[p][q];

        if(p!=n && m!=q){
            System.out.println("addition not perform:");
        }

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println();

         for(int i=0; i<brr.length; i++){
            for(int j=0; j<brr[0].length; j++){
                brr[i][j]=sc.nextInt();
            }
         }
    System.out.println();

    for(int i=0; i<arr.length; i++){
        for(int j=0; j<arr[0].length; j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }

    System.out.println();
    for(int i=0; i<brr.length; i++){
        for(int j=0; j<brr[0].length; j++){
            System.out.print(brr[i][j]+" ");
        }
        System.out.println();
    }

    int crr[][]=new int[n][m];
    for(int i=0; i<crr.length; i++){
        for(int j=0; j<crr[0].length; j++){
            crr[i][j]=arr[i][j]+brr[i][j];
        }
    }
    System.out.println();

    for(int i=0; i<crr.length; i++){
        for(int j=0; j<crr[0].length; j++){
            System.out.print(crr[i][j]+" ");
        }
        System.out.println();
    }
    }
}
