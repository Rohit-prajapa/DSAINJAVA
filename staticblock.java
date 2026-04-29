class test{
    static {
        System.out.println("block1");
    }

     static {
        System.out.println("block2");
    }
}
public class staticblock {
    public static void main(String[] args) {
        test t=new test();
        System.out.println("main");
    }
}
