
import java.util.Scanner;

public class Problem3Rec {
    static void Printtable(int n, int k){
        if(k==1){
            System.out.println(n*k);
            return;
        }
        Printtable(n,k-1);

        System.out.println(n*k);
        return;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.print("enter the number which table is printed: ");
        num=sc.nextInt();

        int k;
        System.out.println("enter the value of k");
        k=sc.nextInt();

        Printtable(num,k);
       
    }
}
