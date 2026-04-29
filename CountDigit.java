import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("enter the number");
        n=sc.nextInt();

        for(int i=n; i>0; i=i/10){
            int ld=i%10;
            System.out.println(ld+" ");
        }
    }
}
