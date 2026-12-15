import org.jspecify.annotations.NonNull;

public record Book(String title, int releaseYear, int pages) {

    @Override
    @NonNull
    public String toString() {
        return "Title: " + title + ", release year: " + releaseYear + ", total pages: " + pages;
    }
}
