public class RemoveExtraSpace {
    public static void main(String[] args) {
        String str="abc  def   ghi    jkl   mno";
        System.out.println(str.replaceAll("\\s+", " "));
    }
}
