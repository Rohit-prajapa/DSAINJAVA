import java.util.Scanner;

public class SumOfallelement2 {
    static int printSum(int[] arr, int idx){
        if(idx==arr.length-1) return arr[idx];
        int sum=printSum(arr, idx+1);
        return arr[idx]+sum;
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

        int c=printSum(arr,idx);
        System.out.println("the sum is :"+c);
    }
}
