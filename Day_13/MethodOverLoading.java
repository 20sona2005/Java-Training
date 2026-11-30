class Student {

    void display(int rollNo) {
        System.out.println("Roll Number: " + rollNo);
    }

    void display(int rollNo, String name) {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
    }

    void display(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class MethodOverLoading {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.display(101);

        s1.display(102, "Sona");

        s1.display("Simi", 21);
    }
}
