import java.util.Date;
import java.util.List;

public class Student {
    public String studentName;
    public Date studentBirthDate;
    public StudentGroups studentGroup;
    public List<Book> studentBooks;

    public Student(String studentName, Date studentBirthDate, StudentGroups studentGroup) {
        this.studentName = studentName;
        this.studentBirthDate = studentBirthDate;
        this.studentGroup = studentGroup;
    }

    @Override
    public String toString() {
        return studentName + " (" + studentBirthDate + "), группа " + studentGroup.getGroupName();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
