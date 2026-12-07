
class Product
{
    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price)
    {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;

        if(!(obj instanceof Product))
            return false;

        Product p = (Product) obj;

        return this.productId == p.productId &&
               this.productName.equals(p.productName) &&
               this.price == p.price;
    }
}
