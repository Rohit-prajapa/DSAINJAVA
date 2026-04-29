public class Constructor2 {
    static class constructor{
        void cons(){
            System.out.println("this is method");
        }

      public constructor() {
        System.out.println("this is constructor: ");
    }
    constructor(int a, int b, int c){
        System.out.println(a+" "+b+" "+c);
    }
    }
    public static void main(String[] args) {
        constructor c1=new constructor();
        constructor c2=new constructor(10,20,30);
        c1.cons();
    }
}
