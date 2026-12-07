package Day_17;

import java.util.*;
import java.util.stream.Collectors;
 
public class Main {
 
    public static void main(String[] args) {
 
        ArrayList<Loan> loans = new ArrayList<>();
 
        loans.add(new Loan(101, "Rahul", "Home", 2500000, 8.5, 20, "Delhi", "Approved"));
        loans.add(new Loan(102, "Amit", "Car", 800000, 9.5, 5, "Mumbai", "Approved"));
        loans.add(new Loan(103, "Priya", "Personal", 300000, 12, 3, "Delhi", "Pending"));
        loans.add(new Loan(104, "Neha", "Education", 500000, 7.5, 7, "Pune", "Approved"));
        loans.add(new Loan(105, "Karan", "Home", 3500000, 8, 25, "Mumbai", "Approved"));
        loans.add(new Loan(106, "Sneha", "Car", 600000, 10, 5, "Delhi", "Rejected"));
        loans.add(new Loan(107, "Arjun", "Personal", 200000, 13, 2, "Pune", "Approved"));
        loans.add(new Loan(108, "Pooja", "Education", 700000, 7, 8, "Delhi", "Pending"));
        loans.add(new Loan(109, "Rohan", "Home", 4000000, 8.2, 20, "Mumbai", "Approved"));
        loans.add(new Loan(110, "Anjali", "Car", 900000, 9, 6, "Pune", "Approved"));
        loans.add(new Loan(111, "Mohit", "Personal", 450000, 11, 4, "Delhi", "Approved"));
        loans.add(new Loan(112, "Simran", "Education", 550000, 7.2, 5, "Mumbai", "Rejected"));
        loans.add(new Loan(113, "Vikas", "Home", 3000000, 8.7, 15, "Pune", "Pending"));
        loans.add(new Loan(114, "Divya", "Car", 750000, 9.8, 5, "Delhi", "Approved"));
        loans.add(new Loan(115, "Aman", "Personal", 250000, 12.5, 3, "Mumbai", "Approved"));
 
        

        loans.stream().forEach(l -> System.out.println(l));

        loans.stream().filter(l -> l.getLoanType().equals("Home"))
                      .forEach(l -> System.out.println(l));

        loans.stream().filter(l -> l.getAmount() > 500000)
                      .forEach(l -> System.out.println(l));

        loans.stream().filter(l -> l.getStatus().equals("Approved"))
                      .forEach(l -> System.out.println(l));

        loans.stream().filter(l -> l.getInterestRate() < 9)
                      .forEach(l -> System.out.println(l));

        loans.stream().filter(l -> l.getLoanType().equals("Personal") && l.getCity().equals("Delhi"))
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getCustomerName())
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getAmount())
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getCustomerName().toUpperCase())
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getAmount() + 50000)
                      .forEach(l -> System.out.println(l));

        loans.stream().sorted(Comparator.comparing(l -> l.getAmount()))
                      .forEach(l -> System.out.println(l));

        loans.stream().sorted(Comparator.comparing((Loan l) -> l.getAmount()).reversed())
                      .forEach(l -> System.out.println(l));

        loans.stream().sorted(Comparator.comparing(l -> l.getCustomerName()))
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getLoanType()).distinct()
                      .forEach(l -> System.out.println(l));

        loans.stream().map(l -> l.getCity()).distinct()
                      .forEach(l -> System.out.println(l));

        long count = loans.stream()
        .filter(l -> l.getStatus().equals("Approved"))
        .count();

        System.out.println(count);

        Loan min = loans.stream()
        .min(Comparator.comparing(l -> l.getAmount()))
        .get();

        System.out.println(min);

        Loan max = loans.stream()
        .max(Comparator.comparing(l -> l.getAmount()))
        .get();

        System.out.println(max);

        Loan maximum = loans.stream()
        .max(Comparator.comparing(l -> l.getInterestRate()))
        .get();

        System.out.println(maximum.getCustomerName());

        Loan maxDuration = loans.stream()
        .max(Comparator.comparing(l -> l.getDuration()))
        .get();

        System.out.println(maxDuration);

        double total = loans.stream()
        .map(l -> l.getAmount())
        .reduce(0.0, (a, b) -> a + b);

        System.out.println("Total Loan Amount: " + total);

        List<Loan> list = loans.stream()
        .filter(l -> l.getStatus().equals("Approved"))
        .collect(Collectors.toList());

        list.forEach(l -> System.out.println(l));

        Map<String, Long> result = loans.stream()
        .collect(Collectors.groupingBy(
                l -> l.getLoanType(),
                Collectors.counting()
        ));

        System.out.println(result);

        Map<String, Double> results = loans.stream()
        .collect(Collectors.groupingBy(
                l -> l.getCity(),
                Collectors.summingDouble(l -> l.getAmount())
        ));

        System.out.println(results);

        Map<String, Optional<Loan>> res = loans.stream()
        .collect(Collectors.groupingBy(
                l -> l.getLoanType(),
                Collectors.maxBy(Comparator.comparing(l -> l.getAmount()))
        ));

        System.out.println(res);

 
    }
}
