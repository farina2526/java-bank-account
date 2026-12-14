import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        List<Book> books = List.of(
                new Book("1", "Книга А", "Автор А", 2000, 100),
                new Book("2", "Книга Б", "Автор А", 2005, 200),
                new Book("3", "Книга В", "Автор Б", 1998, 300),
                new Book("4", "Книга Г", "Автор Б", 2010, 400),
                new Book("5", "Книга Д", "Автор В", 2015, 500),
                new Book("6", "Книга Е", "Автор В", 2020, 600)
        );
        books.forEach(library::add);

        System.out.println("Все книги (" + library.getAll().size() + "):");
        library.getAll().forEach(System.out::println);

        System.out.println("\nПоиск 3: "
                + library.findByIsbn("3").map(Book::getTitle).orElse("не найдено"));
        System.out.println("Поиск 999: "
                + library.findByIsbn("999").map(Book::getTitle).orElse("не найдено"));

        System.out.println("\nКниги Автора А (от старых к новым): "
                + library.titlesByAuthor("Автор А"));

        System.out.println("\nГруппировка по автору:");
        library.groupByAuthor().forEach((author, list) ->
                System.out.println("  " + author + " -> " + list));

        try {
            new Book("", "Книга Ж", "Автор Г", 2000, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            library.add(new Book("1", "Книга А (копия)", "Автор А", 2000, 100));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }

        System.out.println("\nremove(5): " + library.remove("5"));
        System.out.println("remove(999): " + library.remove("999"));

        library.getAll().clear();
        System.out.println("После очистки копии getAll() в библиотеке: " + library.getAll().size() + " книг");
    }
}
