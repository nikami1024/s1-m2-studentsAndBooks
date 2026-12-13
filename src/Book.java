import java.time.Year;

public class Book {
    public String title;
    public String authors;
    public Year releaseYear;
    public int pages;

    public Book(String title, String authors, Year releaseYear, int pages) {
        this.title = title;
        this.authors = authors;
        this.releaseYear = releaseYear;
        this.pages = pages;
    }

    @Override
    public String toString() {
        return title + " (" + authors + ", " + releaseYear + ", " + pages + " стр.)";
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
