package Day_16;

import java.util.*;

class Employee {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

class SalaryComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.salary - e2.salary;
    }
}
class IdComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.id - e2.id;
    }
}
class NameComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.name.compareTo(e2.name);
    }
}

class EmpComMain {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(1, "Arun", 30000));
        list.add(new Employee(2, "Priya", 45000));
        list.add(new Employee(3, "Kiran", 25000));
        list.add(new Employee(4, "Divya", 50000));

        Collections.sort(list, new NameComparator());


        for (Employee e : list) {
            e.display();
        }
    }
}
