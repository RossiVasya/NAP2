public class Book extends Item {
    private String genre;

    public Book(String title, String author, int year, String genre) {
        super(title, author, year);
        this.genre = genre;
        this.type="Book";
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public String toString() {
        return "Book: " + title + " | " + author + " | " + year + " | Genre: " + genre;
    }
}