
import java.util.Scanner;

public class PrintMultiple {
    static void printTable(int n, int k){
        if(k==1){
            System.out.print(n*k+" ");
            return;
        }

        printTable(n, k-1);
        System.out.print(n*k+" ");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the value of n: ");
        n=sc.nextInt();

        int k;
        System.out.println("enter the value of k");
        k=sc.nextInt();

        printTable(n,k);
    }
}
