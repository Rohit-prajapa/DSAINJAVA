public class stringprectics2 {
    public static void main(String[] args) {
        String str="Mr. shahrukh khan";
        System.out.println(str.startsWith("Mr"));
        System.out.println(str.endsWith("an"));
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i));
        }
    }
}
