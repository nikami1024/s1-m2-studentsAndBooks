import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Student {
    public String studentName;
    // it is redundant to use the date of birth and the group, but I wanted to do it just for fun =)
    public Date studentBirthDate;
    public StudentGroups studentGroup;
    public List<Book> studentBooks = new ArrayList<>();

    public Student(String studentName, Date studentBirthDate, StudentGroups studentGroup) {
        this.studentName = studentName;
        this.studentBirthDate = studentBirthDate;
        this.studentGroup = studentGroup;
    }

    public void addBook(Book book) {
        this.studentBooks.add(book);
    }

    public String getName() {
        return studentName;
    }

    public List<Book> getBooks() {
        return studentBooks;
    }

    @Override
    public String toString() {
        return studentName + " (" + studentBirthDate + "), группа " + studentGroup.getGroupName();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentName, student.studentName)
                && Objects.equals(studentBirthDate, student.studentBirthDate)
                && studentGroup == student.studentGroup
                && Objects.equals(studentBooks, student.studentBooks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentName, studentBirthDate, studentGroup, studentBooks);
    }
}
