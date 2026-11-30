import java.util.Scanner;

class ElectricityBill {

    private String name;
    private int consumerId;
    private int units;
    private double bill;

    public void setName(String name) {
        this.name = name;
    }

    public void setConsumerId(int consumerId) {
        this.consumerId = consumerId;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public String getName() {
        return name;
    }

    public int getConsumerId() {
        return consumerId;
    }

    public int getUnits() {
        return units;
    }

    public double getBill() {
        return bill;
    }

    public void calculateBill() {

        if (units <= 50) {
            bill = units * 3;
        } 
        else if (units <= 100) {
            bill = units * 5;
        } 
        else if (units <= 200) {
            bill = units * 7;
        } 
        else {
            bill = units * 10;
        }
    }

    @Override
    public String toString() {
        return "Customer Name: " + name +
               "\nConsumer ID: " + consumerId +
               "\nUnits Consumed: " + units +
               "\nTotal Bill: Rs. " + bill;
    }
}

public class Bill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ElectricityBill e1 = new ElectricityBill();

        e1.setName(sc.nextLine());

        e1.setConsumerId(sc.nextInt());

        e1.setUnits(sc.nextInt());

        e1.calculateBill();

        System.out.println(e1);

    }
}
