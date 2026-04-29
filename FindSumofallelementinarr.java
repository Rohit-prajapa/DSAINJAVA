
import java.util.Scanner;

public class FindSumofallelementinarr {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.print("enter the number of element in arr: ");
        n=sc.nextInt();

        int [] arr=new int[n];
        System.out.print("enter the element :");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }
        System.out.println("the sum of all element in given arr is "+sum);
    }
}
