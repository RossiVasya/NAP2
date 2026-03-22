import com.google.gson.*;
import java.io.*;
import java.util.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Library {
    private List<Item> items = new ArrayList<>();
    private static final Logger logger = LogManager.getLogger(Library.class);

    public void addBook(Scanner sc) {
        System.out.print("Название: ");
        String title = sc.nextLine();

        System.out.print("Автор: ");
        String author = sc.nextLine();

        System.out.print("Год: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Жанр: ");
        String genre = sc.nextLine();

        items.add(new Book(title, author, year, genre));
    }

    public void addJournal(Scanner sc) {
        System.out.print("Название: ");
        String title = sc.nextLine();

        System.out.print("Автор: ");
        String author = sc.nextLine();

        System.out.print("Год: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Издатель: ");
        String publisher = sc.nextLine();

        items.add(new Journal(title, author, year, publisher));
    }

    public void addTextbook(Scanner sc) {
        System.out.print("Название: ");
        String title = sc.nextLine();

        System.out.print("Автор: ");
        String author = sc.nextLine();

        System.out.print("Год: ");
        int year = sc.nextInt();
        sc.nextLine();

        System.out.print("Предмет: ");
        String subject = sc.nextLine();

        items.add(new Textbook(title, author, year, subject));
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public void editItem(int index, String author, int year) {
        if (index >= 0 && index < items.size()) {
            items.get(index).setAuthor(author);
            items.get(index).setYear(year);
        }
    }

    public List<Item> searchByTitle(String title) {
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> searchByAuthor(String author) {
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> filterByType(String type) {
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.getType().equalsIgnoreCase(type)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> filterByYear(int year) {
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.getYear() == year) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Item> filterByYearRange(int from, int to) {
        List<Item> result = new ArrayList<>();
        for (Item item : items) {
            if (item.getYear() >= from && item.getYear() <= to) {
                result.add(item);
            }
        }
        return result;
    }

    public void sortByTitle() {
        items.sort(Comparator.comparing(Item::getTitle));
    }

    public void sortByAuthor() {
        items.sort(Comparator.comparing(Item::getAuthor));
    }

    public void showStatistics() {
        int books = 0, journals = 0, textbooks = 0;

        for (Item item : items) {
            switch (item.getType()) {
                case "Book": books++; break;
                case "Journal": journals++; break;
                case "Textbook": textbooks++; break;
            }
        }

        System.out.println("Books: " + books);
        System.out.println("Journals: " + journals);
        System.out.println("Textbooks: " + textbooks);
    }

    public void saveToJson(String filename) {
        Gson gson = new Gson();

        try (Writer writer = new FileWriter(filename)) {
            gson.toJson(items, writer);
        } catch (IOException e) {
            logger.error("Ошибка сохранения");
            System.out.println("Ошибка сохранения");
        }
    }

    public void loadFromJson(String filename) {
        Gson gson = new Gson();

        try (Reader reader = new FileReader(filename)) {

            JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();
            items.clear();

            for (JsonElement el : array) {
                JsonObject obj = el.getAsJsonObject();
                String type = obj.get("type").getAsString();

                switch (type) {
                    case "Book":
                        items.add(gson.fromJson(obj, Book.class));
                        break;
                    case "Journal":
                        items.add(gson.fromJson(obj, Journal.class));
                        break;
                    case "Textbook":
                        items.add(gson.fromJson(obj, Textbook.class));
                        break;
                }
            }

        } catch (Exception e) {
            logger.error("Ошибка загрузки");
            System.out.println("Ошибка загрузки");
        }
    }

    public void printAll() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println(i + ": " + items.get(i));
        }
    }
}