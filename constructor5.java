public class constructor5 {
    static class cons2{
        int id;
        String name;
        float marks;

    cons2(int id, String name, float marks){
        this.id=id;
        this.marks=marks;
        this.name=name; // curr class ke object ko call karne ke liye 
    }

    void display() {
        System.out.println("id is :"+id);
        System.out.println("marks is "+marks);
        System.out.println("name is "+name);
    }
    }

    public static void main(String[] args) {
        cons2 c11=new cons2(101, "rohit", 56.7f);
        c11.display();

        System.out.println("_______________________________________");

        cons2 c12=new cons2(102, "rahul", 87.5f);
        c12.display();
    }
}
