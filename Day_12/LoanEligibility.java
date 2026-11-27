
import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String gender = sc.next();

        int age = sc.nextInt();

        int experience = sc.nextInt();

        if (gender.equalsIgnoreCase("Male")
                && age >= 25 && age <= 60
                && experience > 5) {

            System.out.println("Loan Approved");

        } else if (gender.equalsIgnoreCase("Female")
                && age >= 21 && age <= 58
                && experience > 4) {

            System.out.println("Loan Approved");

        } else {
            System.out.println("Loan Rejected");
        }


    }
}
