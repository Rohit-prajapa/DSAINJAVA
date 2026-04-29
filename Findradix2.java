
import java.util.Scanner;

public class Findradix2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str;;
        System.out.println("enter the string");
        str=sc.nextLine();

        if(str.matches("[01]+")){
            System.out.println("bunary number (radix=2)");
        }
        else if(str.matches("[0-7]+")){
            System.out.println("octel number(radix=8");
        }
        
        else if(str.matches("[0-9]+")){
            System.out.println("decimal number(radix=10)");

        }
        else if(str.matches("[A-F0-9]+")){
            System.out.println("hexadecimal number(radix=16)");
        }
        else{
            System.out.println("invalid radix");
        }

    }
}
