interface Test{
    void meth1();
    void meth2();
}

class Test2 implements Test{
    public void meth1(){
        System.out.println("meth1 of class");
    }

    public void meth2(){
        System.out.println("meth2 of class ");
    }

    public void meth3(){
        System.out.println("mwth3 of my class ");
    }

}
public class InterfacePrectics {
    public static void main(String[] args) {
        Test t=new Test2();
        t.meth1();
        t.meth2();
    }
}
