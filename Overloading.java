class Test{
    public int max(int a, int b){
        return  a>b? a: b;
    }

    public int max(int a, int b, int c){
        if(a>=b && a>=c) return a;
        else if(b>=c) return b;
        else return c;
    }
}

public class Overloading {
   public static void main(String[] args) {
       Test t= new Test();
      int c= t.max(10,20);
       int d=t.max(19,28,98);
       System.out.println(c);
       System.out.println(d);
   } 
}
