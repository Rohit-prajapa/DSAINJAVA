import java.util.Scanner;

public class FindAllindex {
    static void FindAllIndex(int[] arr, int x, int idx){
        if(idx==arr.length) return ;

        if(arr[idx]==x){
            System.out.print(idx+" ");
        }

         FindAllIndex(arr, x, idx+1);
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

        int x;
        System.out.println("enter the element that is search");
        x=sc.nextInt();
        int idx=0;
       FindAllIndex(arr,x,idx);
    }
}
