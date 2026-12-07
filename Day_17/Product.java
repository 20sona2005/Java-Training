package Day_17;

class Product {

    private int pid;
    private String name;
    private double price;
    private int qty;
    private String city;

    // Constructor
    public Product(int pid, String name, double price, int qty, String city) {
        this.pid = pid;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.city = city;
    }

    // Getters and Setters
    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // toString() method
    @Override
    public String toString() {
        return "Product [pid=" + pid +
                ", name=" + name +
                ", price=" + price +
                ", qty=" + qty +
                ", city=" + city + "]";
    }
}
