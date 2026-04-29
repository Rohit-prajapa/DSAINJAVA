
import java.util.Scanner;

public class SubarrayWithEqualSum {
    static int ArraysSum(int[] arr){
         int totalsum=0;
        for(int i=0; i<arr.length; i++){
            totalsum=totalsum+arr[i];
        }
        return totalsum;
    }
    static boolean EqualSumPartition(int[] arr){
       int totalSum=ArraysSum(arr);

       int prefsum=0;
       for(int i=0; i<arr.length; i++){
        prefsum+=arr[i];
        int suffixsum=totalSum-prefsum;

        if(prefsum==suffixsum){
            return true;
        }
       }
       return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
       System.out.println( EqualSumPartition(arr));
    }
}
