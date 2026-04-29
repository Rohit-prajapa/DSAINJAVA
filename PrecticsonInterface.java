interface Member{
    void callback(); 
}
class store{
    Member mem[] =new Member[100];
    int count=0;

    void register(Member m){
        mem[count++]=m;
    }

    void invitesale(){
        for(int i=0; i<count; i++){
            mem[i].callback();
        }
    }
}
class custmer implements Member{
    String name;
   public custmer(String n) {
        name=n;
    }
    
    public  void callback(){
        System.out.println("ok, i will visit"+name);
    }

}
public class PrecticsonInterface {
    public static void main(String[] args) {
        store s= new store();
        custmer c1=new custmer("rohit ");
        custmer c2= new custmer("satyam");

        s.register(c1);
        s.register(c2);
        s.invitesale();
    }
}
