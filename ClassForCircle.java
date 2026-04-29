class Circle{
    public double radius;

    public double area(){
        return Math.PI*radius*radius;
    }
    public double perimeter(){
        return Math.PI*2*radius;
    }
}

public class ClassForCircle {
    public static void main(String[] args) {
        Circle c1=new Circle();
        Circle c2=new Circle();

        c2.radius=9;
        c1.radius=5;

        System.out.println(c1.area());
        System.out.println(c1.perimeter());
        
         System.out.println(c2.area());
        System.out.println(c2.perimeter());
    }
}
