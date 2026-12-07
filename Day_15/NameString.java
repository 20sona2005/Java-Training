import java.util.*;

class NameString {
    public static void main(String[] args) {

        List<String> users = new ArrayList<>();

        users.add("Ajay");
        users.add("kavita");

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();

        if (users.contains(name)) {
            System.out.println("Name already exists");
        } else {
            users.add(name);
            System.out.println("Name added");
        }

        System.out.println("Users List: " + users);

    }
}
