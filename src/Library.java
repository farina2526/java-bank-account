import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {
    private final Map<String, Book> books = new HashMap<>();

    public void add(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Книга не должна быть null");
        }
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Книга с ISBN " + book.getIsbn() + " уже есть в библиотеке");
        }
        books.put(book.getIsbn(), book);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    public boolean remove(String isbn) {
        return books.remove(isbn) != null;
    }

    public List<Book> getAll() {
        return new ArrayList<>(books.values());
    }

    public List<String> titlesByAuthor(String author) {
        return books.values().stream()
                .filter(b -> b.getAuthor().equals(author))
                .sorted(Comparator.comparingInt(Book::getYear))
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    public Map<String, List<Book>> groupByAuthor() {
        return books.values().stream()
                .collect(Collectors.groupingBy(Book::getAuthor));
    }
}