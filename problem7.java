
import java.util.Scanner;

public class problem7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number ");
        n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter "+n+" element");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                if(arr[i]%3==0 && arr[i]%5==0){
                    System.out.println("hello");
                }
                else if(arr[i]%7==0){
                    System.out.println("hii");
                }
                else{
                    System.out.println(arr[i]+" ");
                }
            }
        }
    }
}
   