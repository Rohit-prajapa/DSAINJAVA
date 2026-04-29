class Parents{
    public Parents(){
        System.out.println("parents constructor: ");
    }
}

class Child extends Parents{
    public Child(){
        System.out.println("child constructor: ");
    }
}

class GrandChild extends Child{
    public GrandChild(){
        System.out.println("Grand child constructor: ");
    }
}

public class Inheritconst {
    public static void main(String[] args){
       GrandChild G= new GrandChild();
    }
}
