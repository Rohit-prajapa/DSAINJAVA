class Car{
    public void Start(){
        System.out.println("car is started : ");
    }
    public void accelerate(){
        System.out.println("car is accelerate: ");
    }
    public void changeGair(){
        System.out.println("car Gair is change : ");
    }
}
class luxurycar extends Car{
    public void changeGair(){
        System.out.println("Autmatics chnage Gair");
    }
    public void openRoof(){
        System.out.println("sunRoof is open: ");
    }

}
public class overridingExamle {
    public static void main(String[] args) {
        // Car c=new Car();
        // c.accelerate();
        // c.Start();
        // c.changeGair();
        // System.out.println();
        // luxurycar c1=new luxurycar();
        // c1.accelerate();
        // c1.changeGair();
        // c1.Start();
        
        Car c=new luxurycar();
        c.changeGair();
        c.accelerate();
        c.Start();
    }
}
