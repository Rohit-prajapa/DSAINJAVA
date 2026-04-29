
import java.util.Scanner;

public class SearchingElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.print("enter the number of element: ");
        n=sc.nextInt();


        int [] arr=new int[n];
        System.out.println("enter the element: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int x=6;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                System.out.println("element is found");
                break;
            }
            else{
                System.out.println("element is not found");
                break;
            }
        }
    }
}
