class outer{
    int x=10;

    class inner{
        int y=20;
        public void innerdisplay(){
            System.out.println(x);
            System.out.println(y);
        }
    }
    public void outerdisplay(){
        inner i=new inner();
        i.innerdisplay();
         System.out.println(i.y);
    }
}

public class Nestedinner {
   public static void main(String[] args) {
    outer o= new outer();
    o.outerdisplay();
   } 
}
