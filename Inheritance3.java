 class grandFather{
        int age=90;
        void grandFather(){
            System.out.println("i am your grandFather");
        }

    }
        class Parents extends grandFather{
            int age=56;
            void Parents(){
                System.out.println("i am your parents");
            }
            
        void display() {
        System.out.println("Parent age: " + age);
        System.out.println("Grandfather age: " + super.age);
    }
        }

public class Inheritance3 {
   
    public static void main(String[] args) {
        Parents p1=new Parents();
        p1.Parents();
        p1.grandFather();
        
    }
}
