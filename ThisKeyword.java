class Rectangle{
    int lenght;
    int breadth;

    Rectangle(int length, int breadth){
        this.lenght=length;
        this.breadth=breadth;
    }
    void display(){
        System.out.println("length: "+this.lenght);
        System.out.println("breadth: "+this.breadth);
    }
}
public class ThisKeyword {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle(10,20);
        r1.display();
    }
}
