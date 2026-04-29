
import java.util.Scanner;

public class cubiod {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int length;
        System.out.println("enter the length of the cuboid");
        length=sc.nextInt();

        int breadth;
        System.out.println("enter the breadth of the cuboid");
        breadth=sc.nextInt();

        int height;
        System.out.println("enter the heigth of the cuboid");
        height=sc.nextInt();

        int volume=length*breadth*height;

        int totalarea=2*(length*breadth+breadth*height+height*length);

        System.out.println("the volume of the cuboid is "+volume);
        System.out.println("the toatl area of the cuboid is "+totalarea);

        sc.close();

    }
}
