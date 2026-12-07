// TASK 1 and TASK 2

import java.util.*;

class Customer {

    int id;
    String name;
    String email;

    Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Customer c = (Customer) obj;

        return email.equals(c.email);
    }

    @Override
    public int hashCode() {

        return Objects.hash(email);
    }

    @Override
    public String toString() {

        return id + " " + name + " " + email;
    }
}

record CustomerRecord(int id, String name, String email) {
}

public class CustomerMain {

    public static void main(String[] args) {

        Customer c1 = new Customer(101, "Sona","sona@gmail.com" );

        Customer c2 = new Customer(102, "sona", "sona@gmail.com");

        Customer c3 = new Customer(103, "Arun", "arun@gmail.com");

        Set<Customer> customers = new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);

        System.out.println("Total Customers: 3");

        System.out.println("Unique Customers: " + customers.size());

        for (Customer c : customers) {
            System.out.println(c);
        }

        System.out.println("\nRECORD COMPARISON");

        CustomerRecord r1 = new CustomerRecord(101, "Sona", "sona@gmail.com");

        CustomerRecord r2 = new CustomerRecord(101, "Sona", "sona@gmail.com");

        System.out.println("Equals: " + r1.equals(r2));

        System.out.println("HashCode: " +
        (r1.hashCode() == r2.hashCode()));

        System.out.println("ToString: " + r1);
    }
}

