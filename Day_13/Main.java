import java.util.Scanner;

abstract class ElectricityBill {

    private String name;
    private int consumerId;
    private int units;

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

    abstract double calculateBill();

    public void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Consumer ID: " + consumerId);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs. " + calculateBill());
    }
}

class DomesticBill extends ElectricityBill {

    @Override
    double calculateBill() {

        int units = getUnits();

        if (units <= 50) {
            return units * 3;
        } 
        else if (units <= 100) {
            return units * 5;
        } 
        else if (units <= 200) {
            return units * 7;
        } 
        else {
            return units * 10;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DomesticBill b1 = new DomesticBill();

        System.out.print("Enter Customer Name: ");
        b1.setName(sc.nextLine());

        System.out.print("Enter Consumer ID: ");
        b1.setConsumerId(sc.nextInt());

        System.out.print("Enter Units Consumed: ");
        b1.setUnits(sc.nextInt());

        System.out.println("\n----- Electricity Bill -----");

        b1.display();

        sc.close();
    }
}