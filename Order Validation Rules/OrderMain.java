
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.*;

interface Greeting {
    void sayHello();
}

public class OrderMain {
     static Optional<Order> findOrderById(List<Order> orders, int id) {

        return orders.stream()
                     .filter(o -> o.orderId == id)
                     .findFirst();
    }
    public static void main(String[] args) {

        Predicate<Order> p1 = o -> o.amount > 0;

        Predicate<Order> p2 = o -> ((String) o.pincode).length() == 6;

        Predicate<Order> p3 = o -> o.stock > 0;

        Predicate<Order> p4 = o -> o.couponExpired == false;

        Predicate<Order> p5 = o -> o.paymentMode.equals("UPI");

        Predicate<Order> finalRule =
                p1.and(p2).and(p3).and(p4).and(p5);

        Predicate<Order> paymentRule =
                p5.or(o -> o.paymentMode.equals("CARD"));

        Predicate<Order> expiredRule = p4.negate();

        List<Order> orders = Arrays.asList(

            new Order(1, 500, "600001", 10, false, "UPI"),
            new Order(2, 700, "600002", 5, false, "CARD"),
            new Order(3, -100, "600003", 4, false, "UPI"),
            new Order(4, 300, "600004", 0, false, "UPI"),
            new Order(5, 400, "1234", 5, false, "UPI"),
            new Order(6, 600, "600006", 8, true, "UPI"),
            new Order(7, 900, "600007", 6, false, "UPI"),
            new Order(8, 200, "600008", 3, false, "COD"),
            new Order(9, 1000, "600009", 9, false, "UPI"),
            new Order(10, 800, "600010", 2, false, "CARD")
        );

        System.out.println("VALID ORDERS:");

        orders.stream()
              .filter(finalRule)
              .forEach(o -> System.out.println("Order ID: " + o.orderId));

        System.out.println("UPI OR CARD ORDERS:");

        orders.stream()
              .filter(paymentRule)
              .forEach(o -> System.out.println("Order ID: " + o.orderId));

        System.out.println("EXPIRED COUPON ORDERS:");

        orders.stream()
              .filter(expiredRule)
              .forEach(o -> System.out.println("Order ID: " + o.orderId));

        System.out.println();

        Function<Double, Double> discount = amount -> amount - (amount * 0.10);

        
        BiFunction<Double, Double, Double> tax = (amount, rate) -> amount * rate / 100;

        
        UnaryOperator<Double> payable = amount -> amount + 50;

        double amount = 1000;

        double discountedAmount = discount.apply(amount);

        double taxAmount = tax.apply(discountedAmount, 18.0);

        double finalAmount = payable.apply(discountedAmount + taxAmount);

        System.out.println("Original Amount: " + amount);
        System.out.println("Discounted Amount: " + discountedAmount);
        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Final Payable Amount: " + finalAmount);


        Optional<Order> result = findOrderById(orders, 1);

        
        System.out.println("Payment Mode:");

        result.map(o -> o.paymentMode)
              .ifPresent(System.out::println);

        
        Order order = result.orElse(
                new Order(0, 0, "000000", 0, false, "NONE"));

        System.out.println("Using orElse():");
        System.out.println("Order ID: " + order.orderId);

        
        Order order2 = result.orElseThrow(
                () -> new RuntimeException("Order not found"));

        System.out.println("Using orElseThrow():");
        System.out.println("Amount: " + order2.amount);

        // Anonymous Inner Class
        Greeting g1 = new Greeting() {
        public void sayHello() {
             System.out.println("Hello! Welcome to our store");
          }
        };

        g1.sayHello();

        // Lambda Expression
        Greeting g2 = () -> System.out.println("Hello! Welcome to our store");

        g2.sayHello();
    }
}