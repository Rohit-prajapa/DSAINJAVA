import java.util.Scanner;

public class SumofN {
    static int SumOfN(int n){
        if(n==0) return 0;
        if(n%2==0) return SumOfN(n-1)-n;
        else return SumOfN(n-1)+n;
      
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

       int c= SumOfN(n);
       System.out.print(c+" ");
    }
}
