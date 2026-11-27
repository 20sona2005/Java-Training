import java.util.Scanner;
public class Check {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String id = scanner.nextLine();
        String password = scanner.nextLine();

        if (id.equals("admin") && password.equals("admin123")) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Login failed.");
        }
    }
}
