
import java.util.*;

public class RetailInventoryManager {

    public static void main(String[] args) {

        HashMap<String, Product> inventory = new HashMap<>();

        // Task 1: Add products
        inventory.put("P101", new Product("P101", "Laptop", "Electronics", 10));
        inventory.put("P102", new Product("P102", "Mouse", "Electronics", 3));
        inventory.put("P103", new Product("P103", "Keyboard", "Electronics", 7));
        inventory.put("P104", new Product("P104", "Chair", "Furniture", 2));
        inventory.put("P105", new Product("P105", "Table", "Furniture", 15));

        System.out.println("ALL PRODUCTS");

        for (Product p : inventory.values()) {
            p.display();
        }

        // Update stock
        System.out.println("\nAFTER STOCK UPDATE");

        inventory.get("P102").stock = 20;
        inventory.get("P102").display();

        // Remove product
        System.out.println("\nAFTER PRODUCT REMOVAL");

        inventory.remove("P105");

        for (Product p : inventory.values()) {
            p.display();
        }

        // Low stock listing
        System.out.println("\nLOW STOCK PRODUCTS");

        for (Product p : inventory.values()) {
            if (p.stock < 5) {
                p.display();
            }
        }

        // Task 2: Comparable sorting
        List<Product> products = new ArrayList<>(inventory.values());

        System.out.println("\nSORTED BY CATEGORY, STOCK AND NAME");

        Collections.sort(products);

        for (Product p : products) {
            p.display();
        }

        // Comparator sorting by stock
        System.out.println("\nSORTED BY STOCK DESCENDING");

        products.sort(Comparator.comparingInt(
                (Product p) -> p.stock).reversed());

        for (Product p : products) {
            p.display();
        }

        // Comparator sorting by name
        System.out.println("\nSORTED BY NAME");

        products.sort(Comparator.comparing(p -> p.name));

        for (Product p : products) {
            p.display();
        }

        // Task 3: ArrayDeque activity log
        System.out.println("\nRECENT STOCK ACTIVITIES");

        ArrayDeque<StockActivity> activities = new ArrayDeque<>();

        addActivity(activities, "Added Laptop - 10 units");
        addActivity(activities, "Added Mouse - 3 units");
        addActivity(activities, "Added Keyboard - 7 units");
        addActivity(activities, "Added Chair - 2 units");
        addActivity(activities, "Added Table - 15 units");
        addActivity(activities, "Updated Mouse stock to 20 units");
        addActivity(activities, "Removed Table from inventory");
        addActivity(activities, "Added Monitor - 5 units");
        addActivity(activities, "Updated Laptop stock to 12 units");
        addActivity(activities, "Added Printer - 8 units");
        addActivity(activities, "Updated Chair stock to 6 units");

        for (StockActivity a : activities) {
            a.display();
        }
    }

    // Add activity and maintain only last 10 records
    static void addActivity(ArrayDeque<StockActivity> activities,
                            String message) {

        activities.addLast(new StockActivity(message));

        if (activities.size() > 10) {
            activities.removeFirst();
        }
    }


        // Task 4: Generic Repository

        System.out.println("\nPRODUCT REPOSITORY");

        Repository<Product> productRepository = new Repository<>();

        productRepository.add(new Product("P201", "Monitor", "Electronics", 12));
        productRepository.add(new Product("P202", "Desk", "Furniture", 8));
        productRepository.add(new Product("P203", "Printer", "Electronics", 5));

        productRepository.displayAll();

        System.out.println("\nSEARCH PRODUCT");

        Product foundProduct = productRepository.findById("P201");

        if (foundProduct != null) {
            foundProduct.display();
        }

        System.out.println("\nSUPPLIER REPOSITORY");

        Repository<Supplier> supplierRepository = new Repository<>();

        supplierRepository.add(new Supplier("S101", "ABC Suppliers", "Chennai"));
        supplierRepository.add(new Supplier("S102", "XYZ Traders", "Bangalore"));
        supplierRepository.add(new Supplier("S103", "Global Stores", "Mumbai"));

        supplierRepository.displayAll();

        System.out.println("\nSEARCH SUPPLIER");

        Supplier foundSupplier = supplierRepository.findById("S102");

        if (foundSupplier != null) {
            foundSupplier.display();
        }

}



