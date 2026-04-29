class Parents{
    public Parents(){
        System.out.println("Non-Parameterized constructor");
    }
    public Parents(int x){
        System.out.println("parameterrized constructor:");

    }
}
class Child extends Parents{
    public Child(){
        System.out.println("Non parameterized constructor");
    }
    public Child(int x){
        System.out.println("parameterrized const");
    }

    public Child(int x, int y){
        super(x);
        System.out.println("2 param of child: ");
    }
}

public class Superconst {
    public static void main(String[] args) {
        Child c=new Child(10,20);
    }
}
