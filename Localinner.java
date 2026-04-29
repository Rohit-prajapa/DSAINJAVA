class outer{
    void display(){
        class inner{
            public void show(){
                System.out.println("hello");
            }
        }

        inner i=new inner();
        i.show();
    }
}

public class Localinner {
    public static void main(String[] args) {
        outer o= new outer();
        o.display();
    }
}
