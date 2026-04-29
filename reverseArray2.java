import java.util.Scanner;

public class reverseArray2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element:");
        n=sc.nextInt();

        int[] arr= new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        int [] brr=new int[n];
        for(int i=arr.length-1, j=0; i>=0; i--, j++){
            brr[i]=arr[n-1-i];
        }

        System.out.println();
        for(int i=0; i<brr.length; i++){
            System.out.print(brr[i]+" ");
        }
    }
}
