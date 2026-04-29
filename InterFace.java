public class InterFace {
    @FunctionalInterface
    interface Myinterface{
        void show(String msg);
    }

   public static void main(String[] args) {
     Myinterface obj=(msg)-> System.out.println(msg);
    obj.show("hello");
}
   }
