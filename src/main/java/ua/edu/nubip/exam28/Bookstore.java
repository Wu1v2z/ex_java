package ua.edu.nubip.exam28;

import java.util.ArrayList;
import java.util.List;

public class Bookstore {
    private List<Book> books;

    public Bookstore() {
        this.books = new ArrayList<>();
    }

    public Bookstore(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    // Це головний специфічний метод книгарні з умови
    public void printBooksAndTotalValueByAuthor(String authorName) {
        double totalValue = 0;
        boolean found = false;

        System.out.println("\nКниги автора \"" + authorName + "\":");
        for (Book book : books) {
            if (book.hasAuthor(authorName)) {
                found = true;
                totalValue += book.getTotalValue();
                System.out.printf("- %s (усі примірники: %.2f грн)%n",
                        book.getTitle(), book.getTotalValue());
            }
        }

        if (!found) {
            System.out.println("Книг цього автора у книгарні немає.");
            return;
        }

        System.out.printf("Загальна вартість знайдених книг: %.2f грн%n", totalValue);
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public void setBooks(List<Book> books) {
        this.books = new ArrayList<>(books);
    }
}

