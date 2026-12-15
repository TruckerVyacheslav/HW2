import java.util.List;

public class Student {
    private final String name;
    public List<Book> books;

    public Student (String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString()
    {
        StringBuilder bookTable = new StringBuilder();
        for (Book book : books) {
            bookTable.append("\n");
            bookTable.append(book.toString());
        }
        return "Name: " + name + bookTable + "\n";
    }
}

