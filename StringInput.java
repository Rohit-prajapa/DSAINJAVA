import java.util.Scanner;

public class StringInput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String s;
        System.out.println("enter the String");
        s=sc.nextLine();

        // for(int i=0; i<s.length(); i++){
        //     System.out.println(s.charAt(i));
        // }

        System.out.println(s.substring(2, 4));
    }
}
