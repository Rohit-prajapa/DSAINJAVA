class Rectangle {
    public int length;
    public int breadth;

    public int area() {
        return length * breadth;
    }

    public int perimeter() {
        return 2 * (length + breadth);
    }
}

public class ClassForRectangle {
    public static void main(String[] args) {

        Rectangle r = new Rectangle();
        r.length = 10;
        r.breadth = 5;

        System.out.println("Area = " + r.area());
        System.out.println("Perimeter = " + r.perimeter());
    }
}