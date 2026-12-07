
public class MainDemo
{
    public static void main(String[] args)
    {

        System.out.println("===== STUDENT DETAILS =====");

        Student s1 = new Student(101, "Sona", "Java", 25000);
        Student s2 = new Student(102, "Priya", "Python", 20000);

        System.out.println(s1);
        System.out.println();
        System.out.println(s2);



        System.out.println("\n===== PRODUCT COMPARISON =====");

        Product p1 = new Product(1, "Laptop", 50000);
        Product p2 = new Product(1, "Laptop", 50000);
        Product p3 = new Product(2, "Mobile", 20000);

        System.out.println("p1 equals p2: " + p1.equals(p2));
        System.out.println("p1 equals p3: " + p1.equals(p3));



        System.out.println("\n===== EMPLOYEE HASHCODE =====");

        Employee e1 = new Employee(101, "Arun", "IT");
        Employee e2 = new Employee(102, "Rahul", "HR");

        System.out.println("Employee 1 HashCode: " + e1.hashCode());
        System.out.println("Employee 2 HashCode: " + e2.hashCode());



        System.out.println("\n===== CUSTOMER COMPARISON =====");

        Customer c1 = new Customer(1, "Sona", "Chennai");
        Customer c2 = new Customer(1, "Sona", "Chennai");
        Customer c3 = new Customer(2, "Priya", "Bangalore");

        System.out.println("c1 equals c2: " + c1.equals(c2));
        System.out.println("c1 equals c3: " + c1.equals(c3));

        System.out.println("Customer 1 HashCode: " + c1.hashCode());
        System.out.println("Customer 2 HashCode: " + c2.hashCode());
        System.out.println("Customer 3 HashCode: " + c3.hashCode());


        System.out.println("\n===== MOVIE DETAILS =====");

        Movie m1 = new Movie(101, "Leo", "Action", 200);
        Movie m2 = new Movie(101, "Leo", "Action", 200);
        Movie m3 = new Movie(102, "Don", "Comedy", 150);

        System.out.println(m1);
        System.out.println();

        System.out.println("m1 equals m2: " + m1.equals(m2));
        System.out.println("m1 equals m3: " + m1.equals(m3));

        System.out.println("Movie 1 HashCode: " + m1.hashCode());
        System.out.println("Movie 2 HashCode: " + m2.hashCode());
        System.out.println("Movie 3 HashCode: " + m3.hashCode());
    }
}

