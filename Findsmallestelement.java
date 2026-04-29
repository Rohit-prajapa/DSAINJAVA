
import java.util.Scanner;

public class Findsmallestelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int [] arr=new int[n];
        System.out.println("enter element: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int min=Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min) min=arr[i];
        }
        System.out.println("the minimul element of in given array is "+min);

    }
}
