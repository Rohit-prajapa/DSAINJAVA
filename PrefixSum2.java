
import java.util.Scanner;

public class PrefixSum2 {
    static int[] prefixsum(int[] arr){
        int n=arr.length;
        int[] pref=new int[n];
        pref[0]=arr[0];
        for(int i=1; i<arr.length; i++){
            pref[i]=pref[i-1]+arr[i];
        }
        return pref;
    }
    static void printArrays(int[] arr){
        int n=arr.length;
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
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

        printArrays(arr);
        int[] ans=prefixsum(arr);
        printArrays(ans);
    }
}
