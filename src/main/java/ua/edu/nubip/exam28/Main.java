package ua.edu.nubip.exam28;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Author shevchenko = new Author("Тарас Шевченко", 1814);
        Author franko = new Author("Іван Франко", 1856);
        Author kotsiubynskyi = new Author("Михайло Коцюбинський", 1864);

        Book kobzar = new Book(
                "Кобзар", Arrays.asList(shevchenko), 2021, 352, 8, 280.50);
        Book zakharBerkut = new Book(
                "Захар Беркут", Arrays.asList(franko), 2020, 240, 5, 190.00);
        Book shadows = new Book(
                "Тіні забутих предків", Arrays.asList(kotsiubynskyi), 2022, 160, 6, 175.75);
        Book anthology = new Book(
                "Українська класика", Arrays.asList(shevchenko, franko), 2023, 480, 3, 420.00);

        Bookstore bookstore = new Bookstore();
        bookstore.addBook(kobzar);
        bookstore.addBook(zakharBerkut);
        bookstore.addBook(shadows);
        bookstore.addBook(anthology);

        System.out.println("=== Демонстрація класів ===");
        System.out.print("Автор: ");
        shevchenko.printFullName();
        System.out.println("\nІнформація про одну книгу:");
        kobzar.printInfo();

        // Зберігаємо дані у файл БД data/bookstore.mv.db — це бонусна частина
        saveToDatabase(bookstore);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nВведіть ПІБ автора: ");
            String authorName = scanner.nextLine();
            bookstore.printBooksAndTotalValueByAuthor(authorName);
        }
    }

    private static void saveToDatabase(Bookstore bookstore) {
        DatabaseManager database = new DatabaseManager();
        try {
            database.createTables();
            for (Book book : bookstore.getBooks()) {
                database.saveBook(book);
            }
            System.out.println("\nДані успішно збережено в локальну БД H2.");
        } catch (SQLException exception) {
            System.out.println("Не вдалося зберегти дані в БД: " + exception.getMessage());
        }
    }
}
