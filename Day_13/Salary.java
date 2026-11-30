class Employee {

    private int empId;
    private String empName;
    private double salary;

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + empId +
               "\nEmployee Name: " + empName +
               "\nSalary: " + salary;
    }
}

public class Salary {
    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.setEmpId(101);
        e1.setEmpName("Sona");
        e1.setSalary(35000.50);

        System.out.println("Employee ID: " + e1.getEmpId());
        System.out.println("Employee Name: " + e1.getEmpName());
        System.out.println("Salary: " + e1.getSalary());

        System.out.println(e1);
    }
}