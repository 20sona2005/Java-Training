
class Product implements Comparable<Product>, RepositoryItem {

    String sku;
    String name;
    String category;
    int stock;

    Product(String sku, String name, String category, int stock) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    @Override
    public String getId() {
        return sku;
    }

    @Override
    public void display() {
        System.out.println(sku + " " + name + " " + category + " " + stock);
    }

    @Override
    public int compareTo(Product p) {

        int result = this.category.compareTo(p.category);

        if (result == 0) {
            result = Integer.compare(p.stock, this.stock);
        }

        if (result == 0) {
            result = this.name.compareTo(p.name);
        }

        return result;
    }
}
