
import java.util.Scanner;

public class PrintMaxElementInArraysRec {
    static int printMax(int[] arr, int idx){
        if(idx==arr.length-1) return arr[idx];

       int ans= printMax(arr, idx+1);
       return Math.max(arr[idx],ans);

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
        
        int idx=0;
        int c=printMax(arr,idx);
        System.out.print(c+" ");
    }
}
