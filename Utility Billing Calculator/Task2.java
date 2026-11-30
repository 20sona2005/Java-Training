
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter consumer category (domestic/commercial/industrial): ");
        String category = sc.nextLine().toLowerCase();

        double fixedCharge = switch (category) {
            case "domestic" -> 50;
            case "commercial" -> 150;
            case "industrial" -> 300;
            default -> -1;
        };

        if (fixedCharge == -1) {
            System.out.println("Invalid consumer category");
        } else {
            System.out.println("Consumer Category: " + category);
            System.out.println("Fixed Charge: Rs. " + fixedCharge);
        }

        sc.close();
    }
}

