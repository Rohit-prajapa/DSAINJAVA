
import java.util.Scanner;

public class Searchingelement2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter the number of element: ");
        n=sc.nextInt();

        int [] arr=new int[n];
        System.out.println("enter element ");

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int x;
        System.out.println("enter the element that is search: ");
        x=sc.nextInt();

        boolean flag=false;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x) flag=true;
            break;
        }
        if(flag==true){
            System.out.println("element found");
        }
        else{
            System.out.println("not found ");
        }
    }
}
