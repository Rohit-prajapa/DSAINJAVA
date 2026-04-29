import java.util.Scanner;

public class FindTargetElement {
     static int  SearchTarget(int[] arr, int x, int idx){
        if(idx==arr.length)  return -1;
        
        if(arr[idx]==x)   return idx;
        

        return  SearchTarget(arr, x, idx+1);
       
    }
    // static boolean SearchTarget(int[] arr, int x, int idx){
    //     if(idx==arr.length)  return false;
        
    //     if(arr[idx]==x)   return true;
        

    //     return  SearchTarget(arr, x, idx+1);
       
    // }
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
        System.out.println("index is :"+SearchTarget(arr,x,idx));
    }
}
