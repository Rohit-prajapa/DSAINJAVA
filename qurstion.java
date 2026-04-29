public class qurstion {
    public static void main(String[] args) {
        String str="rahulprajapati69424@gmail.com";
      int atIndex=str.indexOf("@");
      String username=str.substring(0, atIndex);
      System.out.println("username is "+username);
    }
}
