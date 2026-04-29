class Customer{

    // Data Members
    private String itemno;
    private String name;
    private String address;
    private String pno;

    // ✅ Default Constructor
    public Customer() {
        itemno = "";
        name = "";
        address = "";
        pno = "";
    }

    // ✅ Constructor with name
    public Customer(String name) {
        this.name = name;
    }

    // ✅ Full Constructor
    public Customer(String itemno, String name, String address, String pno) {
        this.itemno = itemno;
        this.name = name;
        this.address = address;
        this.pno = pno;
    }

    // ✅ Getters
    public String getItemno() {
        return itemno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPno() {
        return pno;
    }

    // ✅ Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPno(String pno) {
        this.pno = pno;
    }
}


public class custemertest {
    public static void main(String[] args) {
        
    }
}
