public class Journal extends Item {
    private String publisher;

    public Journal(String title, String author, int year, String publisher) {
        super(title, author, year);
        this.publisher = publisher;
        this.type="Journal";
    }

    public String getPublisher() { return publisher; }

    @Override
    public String getType() {
        return "Journal";
    }

    @Override
    public String toString() {
        return "Journal: " + title + " | " + author + " | " + year + " | Publisher: " + publisher;
    }
}