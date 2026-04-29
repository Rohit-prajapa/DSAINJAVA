public class Stringprectics {
    public static void main(String[] args) {
        String str1="java programm";
        System.out.println(str1);

        String str2=new String ("java");
        System.out.println(str2);

        char c[]={'h','e','l','l','o'};

        String str3=new String(c);
        System.out.println(str3);

        byte b[]={65,66,67,68};
        String str4=new String(b);
        System.out.println(str4);

        String str5="java";
        String str6="java";
        
        System.out.println(str5==str6);

        String str7=new String("java");
        System.out.println(str5==str7);
    }
}
