public class swaptwonumber {
    public static void main(String[] args) {
        int a=9;
        int b=12;
        System.out.print(a+" "+b);
        System.out.println();
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.print(a+" "+b);
    }
}
