import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Random;

public class StudentsGenerator {
    public static String generateStudentsFile (String path) {
        try (var writer = Files.newBufferedWriter(Path.of(path))) {
            Random rnd = new Random();
            int studentsNum = rnd.nextInt(3, 10);

            for (int i = 0; i < studentsNum; i++) {
                writer.append(generateStudent().toString());
            }

        } catch (IOException e) {
            return "Ошибка в записи файла!";
        }

        return "Успешная запись в файл";
    }

    public static Book generateBook () {
        Random rnd = new Random();
        int titleLength = rnd.nextInt(5, 10);
        return new Book(generateString(titleLength),
                rnd.nextInt(1500, 2025),
                rnd.nextInt(1, 1000));
    }

    public static Student generateStudent () {
        Random rnd = new Random();

        int bookNum = rnd.nextInt(5, 10);
        String name = generateString(rnd.nextInt(5, 10));

        ArrayList<Book> books = new ArrayList<>();
        for (int i = 0; i < bookNum; i++) {
            books.add(generateBook());
        }
        return new Student(name, books);
    }

    public static String generateString(int length) {
        String alphabet = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
        Random random = new Random();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(alphabet.length());
            result.append(alphabet.charAt(index));
        }

        return result.toString();
    }
}
