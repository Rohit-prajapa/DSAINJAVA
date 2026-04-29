

class Rectangle{
    public int lenght;
    public int breadth;

    public Rectangle() {
    }

    public int area(){
        return lenght*breadth;
    }

    public int perimeter(){
        return 2*(lenght+breadth);
    }
}

class Square extends Rectangle{

    public int area(){
        return lenght*lenght;
    }
}



public class Inheritance2 {
    public static void main(String[] args) {
        Square s=new Square();
        s.lenght=5;
        System.out.println(s.area());
    }
}
