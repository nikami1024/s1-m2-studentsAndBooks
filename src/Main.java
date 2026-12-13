import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Date;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fileLine;
        String[] inputArray = new String[48]; 
        int indx = 0;
        List<Student> students = new ArrayList<>();

        // read the input file
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt")))
        {
            fileLine = reader.readLine();
            while (fileLine != null)
            {
                inputArray[indx] = fileLine;
                fileLine = reader.readLine();
                indx++;
            }
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

        // reset index for reusing
        indx = 0;

        //parsing lines for students and books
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

                for (StudentGroups stGroup : StudentGroups.values()) {
                    if (stLine[2].equals(stGroup.getGroupName())) {
                        stGroupCode = stGroup;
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

        System.out.println("Студенты:");
        for (Student student : students) {
            System.out.println(student.toString());
        }

    }
}
