public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN не должен быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Автор не должен быть пустым");
        }
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год должен быть от 1450 до 2026, получено: " + year);
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Число страниц должно быть > 0, получено: " + pages);
        }
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public String getIsbn()   { return isbn; }
    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public int getYear()      { return year; }
    public int getPages()     { return pages; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book other = (Book) o;
        return isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {
        return "\"" + title + "\" (" + author + ", " + year + ", " + pages + " с., ISBN " + isbn + ")";
    }
}
