class Super{
    public void meth1(){
        System.out.println("meth1");
    }
    public void meth2(){
        System.out.println("meth2");
    }

}

class sub extends Super{
    public void meth2(){
        System.out.println("Sub meth2");
    }

    public void meth3(){
        System.out.println("meth3");
    }
}
public class Dynamicdispatch {
    public static void main(String[] args) {
        Super su=new sub();
        su.meth1();
        su.meth2();
    }
}
