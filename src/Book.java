import java.time.Year;

public class Book {
    public String bookTitle;
    public String bookAuthors;
    public Year bookReleaseYear;
    public int pages;

    @Override
    public String toString() {
        return bookTitle + " (" + bookAuthors + ", " + bookReleaseYear + ", " + pages + " стр.)";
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
