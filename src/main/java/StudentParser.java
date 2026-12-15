import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StudentParser {
    private final Path path;

    public StudentParser(String filePath) {
        path = Path.of(filePath);
    }

    private Book parseBook(String data) {
        String[] splitData = data.split(", ");
        String title = splitData[0].split(": ")[1];
        int releaseYear;
        int pages;

        try {
            releaseYear = Integer.parseInt(splitData[1].split(": ")[1]);
            pages = Integer.parseInt(splitData[2].split(": ")[1]);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Ошибка формата данных книги!");
        }

        return new Book(title, releaseYear, pages);
    }

    private Student parseStudent(String data) {
        String name = data.split(": ")[1];
        return new Student(name, new ArrayList<>());
    }

    public List<Student> parseStudentsFile() {
        ArrayList<Student> students = new ArrayList<>();

        try (var writer = Files.newBufferedReader(path)) {
            String line;
            Pattern studentNamePattern = Pattern.compile("Name: .*");
            while ((line = writer.readLine()) != null) {
                if (studentNamePattern.matcher(line).matches()) {
                    students.add(parseStudent(line));
                } else {
                    students.getLast().books.add(parseBook(line));
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("ошибка при чтении файла!\n" + e.getMessage());
        }

        return  students;
    }

}
