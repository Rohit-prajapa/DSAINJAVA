class Circle{
    public double radius;

    public Circle(){

    }
    public double area(){
        return Math.PI*radius*radius;
    }
    public double perimeter(){
        return 2*Math.PI*radius;
    }

    public double circumference(){
        return perimeter();
    }
}

class Cylinder extends Circle{
    public double height;

    public Cylinder() {
    }

    public double volume(){
        return Math.PI*radius*radius*height;
    }
}


public class Inheritance {
    public static void main(String[] args) {
        Circle c1= new Circle();
        Cylinder c2=new Cylinder();

        c2.radius=5;
        c2.height=6;
        System.out.println(c2.volume());
        System.out.println(c2.area());
    }
}
