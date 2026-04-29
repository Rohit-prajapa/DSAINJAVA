import java.util.Scanner;
public class problem5 {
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

        int count=0;
        for(int i=0; i<arr.length; i++){
            if(i%2==0) count++;
        }
        System.out.println(count);
    }
}
