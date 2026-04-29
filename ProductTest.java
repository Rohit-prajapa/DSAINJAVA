class Product{
    private String itemno;
    private String name;
    private double price;
    private short qty;

    public Product(String itemno) {
        this.itemno = itemno;
    }

    public Product(String itemno, String name) {
        this.itemno = itemno;
        this.name = name;
    }

    // Full Constructor
    public Product(String itemno, String name, double price, short qty) {
        this.itemno = itemno;
        this.name = name;
        setPrice(price);   // validation
        setQty(qty);
    }

    public String getItemNo() {
        return itemno;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public short getQty() {
        return qty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if(price > 0)
            this.price = price;
    }

    public void setQty(short qty) {
        if(qty >= 0)
            this.qty = qty;
    }
}


public class ProductTest {
    public static void main(String[] args) {
        Product p=new Product("A10");
        Product p1=new Product("A10","homo");
    }
}
