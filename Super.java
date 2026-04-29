class Rectangle{
    int lenght;
    int breadth;

    public Rectangle(){
        lenght=1;
        breadth=1;
    }
    public Rectangle(int l, int b){
        lenght=l;;
        breadth=b;
    }
}

class Cuboid extends Rectangle{
    int height;

    public Cuboid(){
        height=1;
    }
    public Cuboid(int h){
        height=h;
    }
    public Cuboid(int l, int b, int h){
        super(l,b);
        height=h;
    }
    public int Volume(){
        return lenght*breadth*height;
    }
}

public class Super {
    public static void main(String[] args) {
        Cuboid c= new Cuboid(10,20,30);
        System.out.println(c.Volume());
        
    }
}
