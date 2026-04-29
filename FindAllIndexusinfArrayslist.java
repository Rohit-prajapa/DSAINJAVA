import java.util.ArrayList;
import java.util.Scanner;

public class FindAllIndexusinfArrayslist {
    static ArrayList<Integer> FindAllIndex(int[] arr, int x, int idx){
        if(idx==arr.length) return new ArrayList<>();

        ArrayList<Integer>  ans=new ArrayList<>();
        if(arr[idx]==x){
            ans.add(idx);
        }
         ArrayList<Integer> smallans = FindAllIndex(arr,x,idx+1);
         ans.addAll(smallans);
        return ans;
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

       ArrayList<Integer> ans =FindAllIndex(arr,x,idx);

       for(int i:ans){
        System.out.print(i+" ");
       }
    }
}
