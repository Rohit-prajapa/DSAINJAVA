class Student{
    public int roll_no;
    public String name;
    public int m1,m2,m3;
    public String course;

    public int total(){
        return m1+m2+m3;
    }
    public double average(){
        return (m1+m2+m3)/3;
    }
    public char Grade(){
    if(average()>=60) return 'A';
    else return 'B';
}
}
public class Studenttext {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.m1=90;
        s1.m2=87;
        s1.m3=76;
        System.out.println(s1.average());
        System.out.println(s1.total());
        System.out.println(s1.Grade());
    }
}
