import java.util.Scanner;

public class ArithmeticProgrammUsingSwitch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        char ch;
        System.out.println("enter the character: ");
        ch=sc.next().charAt(0);

        int a;
        System.out.println("enter the first number:");
        a=sc.nextInt();

        int b;
        System.out.println("enter the 2nd number");
        b=sc.nextInt();

        switch(ch){
            case '+':
                System.out.println(a+b);
                break;
            case '-':
                System.out.println(a-b);
                break;
            case '*':
                System.out.println(a*b);
                break;
            case '/':
                System.out.println(a/b);
                break;
            default:
                System.out.println("invalid character");
        }
    }
}
