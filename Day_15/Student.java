
class Student
{
    int studentId;
    String studentName;
    String course;
    double fees;

    Student(int studentId, String studentName, String course, double fees)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.fees = fees;
    }

    @Override
    public String toString()
    {
        return "Student ID: " + studentId +
               "\nStudent Name: " + studentName +
               "\nCourse: " + course +
               "\nFees: " + fees;
    }
}
