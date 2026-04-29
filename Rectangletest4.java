class Rectangle{
    private int lenght;
    private int breadth;

    public Rectangle(){
        lenght=1;
        breadth=1;
    }
    public Rectangle(int l, int b){
        lenght=l;
        breadth=b;
    }
    public Rectangle(int s){
        lenght=breadth=s;
    }

}


public class Rectangletest4 {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle();
        Rectangle r2=new Rectangle(10,6);
        Rectangle r3=new Rectangle(10);
    }
}
