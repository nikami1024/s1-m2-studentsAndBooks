import java.time.Year;
import java.util.Objects;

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

    public int getPages() {
        return pages;
    }

    public Year getReleaseYear() {
        return releaseYear;
    }

    @Override
    public String toString() {
        return title + " (" + authors + ", " + releaseYear + " г., " + pages + " стр.)";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return pages == book.pages
                && Objects.equals(title, book.title)
                && Objects.equals(authors, book.authors)
                && Objects.equals(releaseYear, book.releaseYear);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, authors, releaseYear, pages);
    }
}
