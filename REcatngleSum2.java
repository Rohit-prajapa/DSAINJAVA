import java.util.Scanner;

public class REcatngleSum2 {
     static int  findsum(int[][] arr, int l1, int r1, int l2, int r2){
        int sum=0; 
        for(int i=l1; i<=l2; i++){
            for(int j=r1; j<=r2; j++){
                sum=sum+arr[i][j];
            }
        }
        return sum;
    }
    static void findPrefixSum(int[][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=1; j<arr[0].length; j++){
                arr[i][j]+=arr[i][j-1];
            }
        }
    }
    static int findsum2(int[][] arr, int l1, int l2, int r1, int r2){
        int sum=0;

        findPrefixSum(arr);
        for(int i=l1; i<=l2; i++){
             if(r1>=1)
              sum+=arr[i][r2]-arr[i][r1-1];
            else 
                sum+=arr[i][r2];
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of row:");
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

        System.out.println("enter the Rectangle Boundries l1,r1,l2,r2");

        int l1=sc.nextInt();
        int r1=sc.nextInt();
        int l2=sc.nextInt();
        int r2=sc.nextInt();

        System.out.println("Recatngle Sum "+ findsum(arr,l1,r1,l2,r2));
         System.out.println("Recatngle Sum "+ findsum2(arr,l1,l2,r1,r2));
    }
}
