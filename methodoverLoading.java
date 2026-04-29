public class methodoverLoading {
    static int max(int a, int b){
        return (a>b) ? a: b;
    }

     static float max(float x, float y){
        return (x>y) ? x: y;
    }
    public static void main(String[] args) {
         System.out.println(max(10,56));
        System.out.println(max(10.5f,76.8f));
       
    }
}
