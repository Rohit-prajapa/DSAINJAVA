class Rectangle{
    int lenght;
    int breadth;
    int x=10;

    public Rectangle(int lenght, int breadth) {
        this.lenght=lenght;
        this.breadth=breadth;
    } 
}
class Cuboid extends Rectangle{
    int height;
    int x=20;

    public Cuboid(int lenght, int breadth, int height) {
        super(lenght,breadth);
        this.height=height;
    }

    void display(){
        System.out.println(super.x);
        System.out.println(x);
    }
    
}

public class Superkeyword {
    public static void main(String[] args) {
        Cuboid c=new Cuboid(10,5,5);
        c.display();
    }
}
