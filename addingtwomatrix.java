import java.util.Scanner;

public class addingtwomatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n ;
        System.out.print("enter the number of row int first matrix: ");
        n=sc.nextInt();

         int m;
        System.out.print("enter the number of row in column matrix: ");
        m=sc.nextInt();

        int p;
        System.out.print("enter the number of row in 2nd matrix:");
        p=sc.nextInt();

        int q;
        System.out.print("enter the number of column in 2nd matrix:");
        q=sc.nextInt();

        int [][] arr=new int[n][m];
        int [][] brr=new int[p][q];

    for(int i=0; i<arr.length; i++){
        for(int j=0; j<arr[0].length; j++){
            arr[i][j]=sc.nextInt();
        }
    }
    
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
}
System.out.println();
for(int i=0; i<brr.length; i++){
    for(int j=0; j<brr[0].length; j++){
        System.out.print(brr[i][j]+" ");
    }
}
int[][] crr = new int[n][m];

for(int i = 0; i < n; i++){
    for(int j = 0; j < m; j++){
        crr[i][j] = arr[i][j] + brr[i][j];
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
