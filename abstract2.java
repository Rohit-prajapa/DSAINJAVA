abstract class Shape{
    abstract public double  perimeter();
    abstract public double area();
}
class circle extends Shape{
    double radius;
    public double  perimeter(){
        return 2*Math.PI*radius;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
}

class rectangle extends Shape{
    double lenght;
    double breadth;

    public double perimeter(){
        return 2*(lenght+breadth);
    }
    public double area(){
        return lenght*breadth;
    }
}



public class abstract2 {
    public static void main(String[] args) {
        rectangle r=new rectangle();
        r.lenght=10;
        r.breadth=5;
        System.out.println(r.area());
    }
}
