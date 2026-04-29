
import java.util.Scanner;

public class DisplayWebsite {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String url;
        System.out.println("enter the url:");
        url=sc.nextLine();

        String ext=url.substring(url.lastIndexOf(".")+1);
        switch(ext){
            case "com":
                System.out.println("comercial website");
                break;
            case "org":
                System.out.println("organization");
                break;
            case "net":
                System.out.println("network");
                break;
            default:
                System.out.println("invalid website");
        }
    }
}
