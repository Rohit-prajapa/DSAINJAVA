
import java.util.Scanner;

public class Findingmaxelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

    int [] arr=new int[n];
    System.out.println("enter element");
    for(int i=0; i<arr.length; i++){
        arr[i]=sc.nextInt();
    }
    int mx=Integer.MIN_VALUE;
    for(int i=0; i<arr.length; i++){
        if(arr[i]>mx) mx=arr[i];
    }
    System.out.println("the largest element is "+mx);
    }
}
