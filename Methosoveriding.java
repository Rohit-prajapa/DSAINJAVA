class Super{
    public void display(){
        System.out.println("hello");
    }
}
class sub extends Super{
    public void display(){
        System.out.println("hello welcome");
    }
}
public class Methosoveriding {
    public static void main(String[] args) {
        Super su=new sub();
        su.display();
    }
}
