
class Supplier implements RepositoryItem {

    String supplierId;
    String supplierName;
    String location;

    Supplier(String supplierId, String supplierName, String location) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.location = location;
    }

    @Override
    public String getId() {
        return supplierId;
    }

    @Override
    public void display() {
        System.out.println(supplierId + " " + supplierName + " " + location);
    }
}
