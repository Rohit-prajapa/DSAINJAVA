class Rectangle{
    private int lenght;
    private int breadth;



    public double  getlength(){
        return lenght;
    }

    public double getbreadth(){
        return breadth;
    }

    public void setlength(int l){
        if(lenght>0)
            lenght=l;
        else lenght=0;
    }
    public void setbreadth(int b){
        if(breadth>0)
           breadth=b;
        else breadth=0;
    }
    public int area(){
        return lenght*breadth;
    }
    public int perimeter(){
        return 2*(lenght+breadth);
    }

}


public class Rectangletest3 {
    public static void main(String[] args) {
        Rectangle r=new Rectangle();
        r.setlength(10);
        r.setbreadth(5);
        System.out.println(r.area());
        System.out.println(r.perimeter());
        System.out.println(r.getlength());
        System.out.println(r.getbreadth());
        
    }
}
