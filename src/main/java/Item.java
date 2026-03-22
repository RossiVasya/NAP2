abstract public class Item {
    protected String type;
    protected String title;
    protected String author;
    protected int year;

    public Item(String title, String author, int year){
        this.title=title;
        this.author=author;
        this.year=year;
    }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    public void setTitle(String title) {this.title=title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }

    public abstract String getType();
}
