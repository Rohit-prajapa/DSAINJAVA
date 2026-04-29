public class class_or_object {
       int a=90;
        void hello(){
            System.out.println("this is non static: ");
        }
        static  void hii(){
            System.out.println("this is static ");
        }
    public static void main(String[] args) {
       int b=80;
       class_or_object c1=new class_or_object();
       System.out.println(c1.a);
       c1.hii();

       System.out.println(b);
       hii();

    }
}
