import java.util.Scanner;

public class Deletionelementinarr {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter the number of element ");
        n=sc.nextInt();

        int [] arr=new int[n];
        System.out.println("enter the element");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        int x;
        System.out.println("enter the element that is delete");
        x=sc.nextInt();

        int index=-1;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                index=i;
                break;
            }
        }
        if(index==-1){
            System.out.print("element is not found: ");
        }
        else{
            for(int i=index; i<n-1;i++){
                arr[i]=arr[i+1];
            }
            n--;

            for(int i=0; i<n; i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
