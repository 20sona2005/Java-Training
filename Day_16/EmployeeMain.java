package Day_16;
import java.util.ArrayList;
import java.util.Collections;
class Employee implements Comparable<Employee> {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee e) {
        return this.salary - e.salary;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

class EmployeeMain {

    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Arun", 30000));
        list.add(new Employee(2, "Priya", 45000));
        list.add(new Employee(3, "Kiran", 25000));
        list.add(new Employee(4, "Divya", 50000));

        Collections.sort(list);

        for (Employee e : list) {
            e.display();
        }
    }
}