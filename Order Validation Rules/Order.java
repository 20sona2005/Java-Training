
class Order {

    int orderId;
    double amount;
    String pincode;
    int stock;
    boolean couponExpired;
    String paymentMode;

    Order(int orderId, double amount, String pincode, int stock,
          boolean couponExpired, String paymentMode) {

        this.orderId = orderId;
        this.amount = amount;
        this.pincode = pincode;
        this.stock = stock;
        this.couponExpired = couponExpired;
        this.paymentMode = paymentMode;
    }
}