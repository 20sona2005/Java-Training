package Day_14;

interface Payment {

    void pay();
}

class GooglePay implements Payment {

    public void pay() {
        System.out.println("Payment using Google Pay");
    }
}

class PhonePe implements Payment {

    public void pay() {
        System.out.println("Payment using PhonePe");
    }
}

class Pay {

    public static void main(String[] args) {

        GooglePay g = new GooglePay();
        g.pay();

        PhonePe p = new PhonePe();
        p.pay();
    }
}
