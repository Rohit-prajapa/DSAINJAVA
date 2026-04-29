import java.util.ArrayList;
public class ArraysList {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(90);
        a.add(70);
        a.add(20);
        a.add(10);
        System.out.println(a);

        System.out.println(a.get(1));

        for(int i=0; i<a.size(); i++){
            System.out.println(a.get(i));
        }

        a.add(1,100);
        System.out.println(a);

        a.set(1,10); 
        System.out.println(a);

        a.remove(1);
        System.out.println(a);
        
    }
}
