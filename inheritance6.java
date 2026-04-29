class company_ceo{
    String c_name="tata";
    void ceo(String name){
        System.out.println("comapny name is "+c_name);
        System.out.println("ceo name "+name);
    }
}
    class business_head extends company_ceo{
        void BA(){
            System.out.println("comapny name is "+super.c_name);
            System.out.println("business develpor");
        }
    }
    class HR extends business_head{
        void hr_details(int id,String name){
            System.out.println("hr id "+id);
            System.out.println("hr name"+name);
            System.out.println("comapny name "+super.c_name);
        }
    }

public class inheritance6 {
    public static void main(String[] args) {
        HR h1=new HR();
        h1.BA();
        h1.ceo("mr . Roy");
    }
}
