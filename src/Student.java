import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Student {
    public String studentName;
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

    public List<Book> getBooks() {
        return studentBooks;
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
