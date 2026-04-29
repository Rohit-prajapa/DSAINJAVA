
import java.util.ArrayList;
import java.util.Collections;

public class Problems {
    static void reverseList( ArrayList<Integer> list){
        int i=0;
        int j=list.size()-1;
        while(i<j){
            Integer temp=Integer.valueOf(list.get(i));
            list.set(i,list.get(j));
            list.set(j, temp);
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        System.out.print("Original list is : ");
        System.out.println(list);
        Collections.reverse(list);
        // reverseList(list);
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);


        ArrayList<String> l1=new ArrayList<>();
        l1.add("rohit");
        l1.add("satyam");
        l1.add("welcom");

        System.out.println(l1);
        Collections.sort(l1);
        System.out.println(l1); 
   }
}
