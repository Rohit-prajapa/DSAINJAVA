import java.util.Scanner;

class Student{
    private int roll_no;
    private String name;
    private String dept;
    private String subject;


    public Student(int roll_no){
        this.roll_no=roll_no;
    }

    public Student(String name, int roll_no){
        this.name=name;
        this.roll_no=roll_no;
    }

    public Student(int roll_no, String name, String dept, String subject){
        this.roll_no=roll_no;
        this.name=name;
        this.subject=subject;
        this.dept=dept;
    }

    public int getRoll_no(){
        return roll_no;
    }

    public String getName(){
        return name;
    }

    public String getDept(){
        return dept;
    }

    public String getSubject(){
        return subject;
    }

    public void setSubject(String mm){
        subject=mm;
    }

      public String toString() {
        return "Roll No: " + roll_no +
               "\nName: " + name +
               "\nDepartment: " + dept +
               "\nSubject: " + subject;
    }
}


public class Student2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();  // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        // Create object
        Student s1 = new Student(roll, name, dept, subject);

        // Print details
        System.out.println("\nStudent Details:");
        System.out.println(s1);

        sc.close();
    }
    }

