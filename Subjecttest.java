class Subject{
    private String subId;
    private String name;
    private int maxmarks;
    private int marksobtain;

    public Subject(String subId){
        this.subId=subId;
    }

    public Subject(String subId, String name){
        this.name=name;
        this.subId=subId;
    }
    public Subject(String subId, String name, int maxmarks, int marksobtain){
        this.subId=subId;
        this.name=name;
        this.maxmarks=maxmarks;
        this.marksobtain=marksobtain;
    }

    public String getsubId(){
        return subId;
    }
    public String getname(){
        return name;
    }

    public int getmaxmarks(){
        return maxmarks;
    }
    public int getmarksobtain(){
        return marksobtain;
    }

    public void setmaxmarks(int mm){
        maxmarks=mm;
    }

    public void setmaxobtain(int mo){
        marksobtain=mo;
    }

    public String toString() {
        return "Subject ID: " + subId +
               ", Name: " + name +
               ", Max Marks: " + maxmarks +
               ", Marks Obtained: " + marksobtain;
    }

}


public class Subjecttest {
    public static void main(String[] args) {
        Subject subs []= new Subject[3];
        subs[0]=new Subject("101","DS",100,89);
        subs[1]=new Subject("102","opreting system",100,90);
        subs[2]=new Subject("103","computer networks",100,94);

        for(Subject s:subs){
            System.out.println(s);
        }
    }
}
