import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Date;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        int indx = 0;
        List<Student> students = new ArrayList<>();

        // reading the input file
        Path path = Path.of("input.txt");
        List<String> inputArray = Files.readAllLines(path, StandardCharsets.UTF_8);

        // parsing lines for students and books
        for (String s : inputArray) {
            // empty line
            if (s.isEmpty()) {
                indx = 0;
                continue;
            }

            // line with student info
            if (indx == 0) {
                String[] stLine = s.split("; ");
                String stName = stLine[0];
                Date stBirthDate = Date.valueOf(stLine[1]);
                StudentGroups stGroupCode = StudentGroups.FREE;

                if (stLine.length > 2) {
                    for (StudentGroups stGroup : StudentGroups.values()) {
                        if (stLine[2].equals(stGroup.getGroupName())) {
                            stGroupCode = stGroup;
                        }
                    }
                }

                Student student = new Student(stName, stBirthDate, stGroupCode);
                students.add(student);
                indx++;
                continue;
            }

            // line with book info
            if (indx >= 1) {
                String[] bookLine = s.split("; ");
                String bookTitle = bookLine[0];
                String bookAuthors = bookLine[1];
                Year bookReleaseYear = Year.parse(bookLine[2]);
                int bookPages = Integer.parseInt(bookLine[3]);
                Book book = new Book(bookTitle, bookAuthors, bookReleaseYear, bookPages);

                students.getLast().addBook(book);
                indx++;
            }
        }

        // nice and good-looking output of initial data
        System.out.println("Исходные данные\n\uD83C\uDF93 Студенты и их книги:\n");
        for (Student student : students) {
            System.out.println(student.toString());
            for (Book stBook : student.getBooks()) {
                System.out.println("\uD83D\uDCDA " + stBook.toString());
            }
        }
        System.out.println("\n=====================================\n");

        // The Single Stream
        students.stream()
                // checking that each student have enough books
                .peek(e -> {
                    if (e.getBooks() == null || e.getBooks().size() < 5) {
                        throw new IllegalArgumentException(
                                "У студента " + e.getName() + " меньше 5 книг - всего "
                                        + (e.getBooks() == null ? "null" : e.getBooks().size()) + " шт.");
                    }
                })
                .peek(System.out::println)
                .flatMap(s -> s.getBooks().stream())
                .distinct()
                // sorting books from thick to thin
                .sorted((a,b) -> b.getPages() - a.getPages())
                .filter(b -> b.getReleaseYear().getValue() > 2000)
                .limit(3)
                .map(Book::getReleaseYear)
                // short circuit is here
                .findFirst()
                .ifPresentOrElse(
                        releaseYear -> System.out.println("\nГод выпуска найденной книги: " + releaseYear),
                        () -> System.out.println("\nИскомая книга отсутствует")
                );

    }
}
