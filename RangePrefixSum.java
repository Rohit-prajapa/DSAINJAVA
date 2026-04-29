
import java.util.Scanner;

public class RangePrefixSum {
    static int[] prefixSum(int[] arr){
        int n=arr.length;
        for(int i=1; i<arr.length; i++){
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }
    static void printArrays(int[] arr){
        int n=arr.length;
        for(int i=1; i<n; i++){
            System.out.print(arr[i]+" ");
        }
       System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();

        int[] arr=new int[n+1];
        System.out.println("enter "+n+" element");

        for(int i=1; i<=n; i++){
            arr[i]=sc.nextInt();
        }

        printArrays(arr);
       int[] prefsum = prefixSum(arr);

        int q;
        System.out.println("enter the number of queries: ");
        q=sc.nextInt();

        while(q-->0){
            System.out.println("enter the range: ");
            int l=sc.nextInt();
            int r=sc.nextInt();

            int ans=prefsum[r]-prefsum[l-1];

            System.out.println("sum is "+ans);
        }
    }
}
