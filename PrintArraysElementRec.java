
import java.util.Scanner;

public class PrintArraysElementRec {
    static void printArraysElement(int[] arr, int idx){
        if(idx==arr.length) return;

        System.out.print(arr[idx]+" ");
        printArraysElement(arr, idx+1);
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
        printArraysElement(arr,idx);
        
    }
}
