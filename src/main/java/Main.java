import java.nio.file.*;
import java.util.List;

public class Main {
    static void main()  {
        System.out.println(StudentsGenerator.generateStudentsFile("students.txt"));

        StudentParser parser = new StudentParser("students.txt");
        List<Student> students = parser.parseStudentsFile();

    }


}
