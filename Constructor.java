class Rectangle{
    private double lenght;
    private double breadth;

    public Rectangle() {
        lenght=1;
        breadth=1;
    }
    public Rectangle(int l, int b){
        lenght=l;
        breadth=b;
    } 

    public double area(){
        return lenght*breadth;
    }
}


public class Constructor {
    public static void main(String[] args) {
        Rectangle r= new Rectangle();
        Rectangle r1=new Rectangle(10,8);
        System.out.println(r1.area());
    }
}
