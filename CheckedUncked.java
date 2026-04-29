public class CheckedUncked {
    static void fun1(){  
        System.out.println("hii");
}
static void fun2(){
    fun1();
}
static void fun3(){
    fun2();
}
    public static void main(String[] args) {
        fun3();
    }
}
