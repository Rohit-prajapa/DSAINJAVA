public class OverloadedMethodtocalculate {
    static int area(int l,int b){
        return l*b;
    }
    static float area(float r){
        return (float)Math.PI*r*r;
    }
    public static void main(String[] args) {
        System.out.println(area(10,5));
        System.out.println(area(5.2f));
    }
}
