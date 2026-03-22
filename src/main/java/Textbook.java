public class Textbook extends Item {
    private String subject;

    public Textbook(String title, String author, int year, String subject) {
        super(title, author, year);
        this.subject = subject;
        this.type="Textbook";
    }

    public String getSubject() { return subject; }

    @Override
    public String getType() {
        return "Textbook";
    }

    @Override
    public String toString() {
        return "Textbook: " + title + " | " + author + " | " + year + " | Subject: " + subject;
    }
}
