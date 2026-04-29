public class NumberIsBinaryOrNot {
    public static void main(String[] args) {
        int b=101000101;
        String str=b+"";
        System.out.println(str.matches("[01]*"));
    }
    
}
