abstract class Super{
    public Super(){
        System.out.println("constructor call: ");
    }
    public void meth1(){
        System.out.println("Meth 1 or super");
    }
     abstract public void meth2();
}
class sub extends Super{
    public void meth2(){
        System.out.println("sub of meth2");
    }
}
public class absolute {
    public static void main(String[] args) {
        Super s=new sub();
        s.meth1();
        s.meth2();
    }
}
