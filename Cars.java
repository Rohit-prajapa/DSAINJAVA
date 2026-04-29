import java.util.*;

public class Cars {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);

        // String[] cars={"bmw"," audi","ford","volvo"};
        // System.out.println(cars[cars.length-1]);
        // List li=new ArrayList();
        // li.add("rohit");
        // li.add(56);
        // li.add(6.3);

        // System.out.println(li);
        // li.add(1,"world");
        // System.out.println(li);

        // li.add(3,"rohit");
        // System.out.println(li);

        // li.set(1, "rohit");
        // System.out.println(li);
        // li.set(1, "world");
        // System.out.println(li);

        // System.out.println(li.get(0));

    //    
    
// LinkedList<Integer> list=new LinkedList<>();
// list.add(12);
// list.add(90);
// list.add(60);
// System.out.println(list);

// list.remove();

Vector<Integer> v=new Vector<>();
System.out.println("Initial capacity of vector is "+v.capacity());
v.add(20);
v.add(20);
v.add(20);
v.add(20);
v.add(20);

v.add(20);
v.add(20);
v.add(20);
v.add(20);
v.add(20);
v.add(80);
v.add(100);

v.add(200);

System.out.println(v.capacity());

System.out.println(v);
System.out.println(v.firstElement());
System.out.println(v.lastElement());
System.out.println(v.isEmpty());
System.out.println(v.size());
System.out.println(v.get(0));
System.out.println(v.removeAll(v));
// v.clear();
v.removeElement(100);
System.out.println(v);
v.removeElementAt(1);
System.out.println(v);
System.out.println(v);
v.removeAllElements();
System.out.println(v);

}
}
