public class stringmethod {
    public static void main(String[] args) {
        String str=new String("rohit");
        System.out.println(str.length());
        System.out.println(str.toUpperCase());

        String str2="    rohit   prajapati    ";
        System.out.println(str2.trim());

            String str1=str2.substring(3);

            String str4=str2.replace('o', 'p');
            System.out.println(str4);
        System.out.println(str1);
    }
}
