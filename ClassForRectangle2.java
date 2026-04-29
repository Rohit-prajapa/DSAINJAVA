class Rectangle2{
    public int length;
    public int breadth;

    public int area(){
        return length*breadth;
    }
    public int perimeter(){
        return 2*(length+breadth);
    }
    Boolean issquare(){
        if(length==breadth) return true;
        else return false;
    }
}

public class ClassForRectangle2 {
    public static void main(String[] args) {
        Rectangle2 r= new Rectangle2();
        r.length=9;
        r.breadth=10;
        System.out.println(r.area()); 
        System.out.println(r.perimeter());
        System.out.println(r.issquare());
    }
}
