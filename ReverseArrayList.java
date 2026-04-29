import java.util.ArrayList;
public class ReverseArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> l1=new ArrayList<>();

        l1.add(0);
        l1.add(10);
        l1.add(3);
        l1.add(5);
        l1.add(22);
        l1.add(10);

        System.out.println(l1);

        for(int i=l1.size()-1; i>=0; i--){
            System.out.print(l1.get(i)+" ");
        }

    }
}
