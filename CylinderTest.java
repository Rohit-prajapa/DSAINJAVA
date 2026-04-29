class Cylinder{
    public double radius;
    public double height;

    public double area(){
        return 2*Math.PI*radius*height;
    }
    public double volume(){
        return Math.PI*radius*radius*height;
    }
    public double surfacearea(){
        return 2*Math.PI*radius*(radius+height);
    }

}
public class CylinderTest {
    public static void main(String[] args) {
        Cylinder c=new Cylinder();
        c.radius=5;
        c.height=10;
        System.out.println(c.area());
          System.out.println(c.surfacearea());
          System.out.println(c.volume());
        
    }
}
