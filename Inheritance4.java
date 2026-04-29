class manager{
    int id=1015;
    void work(){
        System.out.println("managing team");
    }
}

class emp extends manager{
    int id=4545;
    void work(){
        System.out.println("developing software");
    }

    void printid(){
        System.out.println("manager id "+super.id);
        System.out.println("emp id is "+id);
    }
}

public class Inheritance4 {
    public static void main(String[] args) {
        emp e1=new emp();
        e1.work();
        e1.printid();

    }
}
