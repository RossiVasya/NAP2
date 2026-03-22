import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Scanner;

public class Main {
    private static final String ADMIN_PASSWORD = "admin";
    private static Library manager = new Library();
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Программа запущена");
        Scanner sc = new Scanner(System.in);

        manager.loadFromJson("library.json");

        while (true) {
            System.out.println("\n1. Добавить книгу");
            System.out.println("2. Добавить журнал");
            System.out.println("3. Добавить учебник");
            System.out.println("4. Показать все");
            System.out.println("5. Удалить (админ)");
            System.out.println("6. Редактировать (админ)");
            System.out.println("7. Поиск по названию");
            System.out.println("8. Поиск по автору");
            System.out.println("9. Фильтр по типу");
            System.out.println("10. Фильтр по году");
            System.out.println("11. Диапазон лет");
            System.out.println("12. Сортировка по названию");
            System.out.println("13. Сортировка по автору");
            System.out.println("14. Статистика");
            System.out.println("15. Сохранить в JSON");
            System.out.println("16. Загрузить из JSON");
            System.out.println("0. Выход");

            int choice = sc.nextInt();
            sc.nextLine(); // очистка

            switch (choice) {
                case 1:
                    manager.addBook(sc);
                    logger.info("Добавлена книга");
                    manager.saveToJson("library.json");
                    break;
                case 2:
                    manager.addJournal(sc);
                    logger.info("Добавлен журнал");
                    manager.saveToJson("library.json");
                    break;
                case 3:
                    manager.addTextbook(sc);
                    logger.info("Добавлен учебник");
                    manager.saveToJson("library.json");
                    break;
                case 4:
                    manager.printAll();
                    logger.info("Просмотр всего фонда");
                    break;
                case 5:
                    if (checkAdmin(sc)) {
                        deleteItem(sc);
                        logger.info("Предмет удален");
                        manager.saveToJson("library.json");
                    }
                    break;
                case 6:
                    if (checkAdmin(sc)) {
                        editItem(sc);
                        logger.info("Предмет изменен");
                        manager.saveToJson("library.json");
                    }
                    break;
                case 7:
                    searchByTitle(sc);
                    logger.info("Поиск по названию");
                    break;
                case 8:
                    searchByAuthor(sc);
                    logger.info("Поиск по автору");
                    break;
                case 9:
                    filterByType(sc);
                    logger.info("Фильтрация по типу");
                    break;
                case 10:
                    filterByYear(sc);
                    logger.info("Фильтрация по году");
                    break;
                case 11:
                    filterByYearRange(sc);
                    logger.info("Фильтрация по промежутку лет");
                    break;
                case 12:
                    manager.sortByTitle();
                    logger.info("Сортировка по названию");
                    System.out.println("Отсортировано по названию");
                    break;
                case 13:
                    manager.sortByAuthor();
                    logger.info("Сортировка по автору");
                    System.out.println("Отсортировано по автору");
                    break;
                case 14:
                    manager.showStatistics();
                    logger.info("Просмотр статистики");
                    break;
                case 15:
                    logger.info("Сохранение в файл");
                    manager.saveToJson("library.json");
                    break;
                case 16:
                    logger.info("Загрузка из файла");
                    manager.loadFromJson("library.json");
                    break;
                case 0:
                    logger.info("Программа завершила работу");
                    manager.saveToJson("library.json");
                    return;
                default:
                    System.out.println("Ошибка выбора");
                    break;
            }
        }
    }

    public static void deleteItem(Scanner sc){
        System.out.print("Index: ");
        int index = sc.nextInt();
        manager.removeItem(index);
    }

    public static void editItem(Scanner sc){
        System.out.print("Index: ");
        int i = sc.nextInt();
        sc.nextLine();

        System.out.print("Новый автор: ");
        String author = sc.nextLine();

        System.out.print("Новый год: ");
        int year = sc.nextInt();

        manager.editItem(i, author, year);
    }

    public static void searchByTitle(Scanner sc){
        System.out.print("Введите название: ");
        manager.searchByTitle(sc.nextLine()).forEach(System.out::println);
    }

    public static void searchByAuthor(Scanner sc){
        System.out.print("Введите автора: ");
        manager.searchByAuthor(sc.nextLine()).forEach(System.out::println);
    }

    public static void filterByType(Scanner sc){
        System.out.print("Тип (Book/Journal/Textbook): ");
        manager.filterByType(sc.nextLine()).forEach(System.out::println);
    }

    public static void filterByYear(Scanner sc){
        System.out.print("Год: ");
        manager.filterByYear(sc.nextInt()).forEach(System.out::println);
    }

    public static void filterByYearRange(Scanner sc){
        System.out.print("От: ");
        int from = sc.nextInt();
        System.out.print("До: ");
        int to = sc.nextInt();
        manager.filterByYearRange(from, to).forEach(System.out::println);
    }

    private static boolean checkAdmin(Scanner sc) {
        System.out.print("Password: ");
        return sc.nextLine().equals(ADMIN_PASSWORD);
    }
}