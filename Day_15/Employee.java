class Employee
{
    int employeeId;
    String employeeName;
    String department;

    Employee(int employeeId, String employeeName, String department)
    {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    @Override
    public int hashCode()
    {
        return java.util.Objects.hash(employeeId, employeeName, department);
    }
}