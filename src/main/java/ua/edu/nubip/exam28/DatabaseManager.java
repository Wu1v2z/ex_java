package ua.edu.nubip.exam28;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String URL = "jdbc:h2:./data/bookstore";

    public DatabaseManager() {
    }

    public void createTables() throws SQLException {
        try (Connection connection = DriverManager.getConnection(URL);
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS authors (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                    "full_name VARCHAR(255) NOT NULL, " +
                    "birth_year INT, " +
                    "UNIQUE (full_name, birth_year))");

            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS books (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                    "title VARCHAR(255) NOT NULL, " +
                    "publication_year INT, " +
                    "page_count INT, " +
                    "copy_count INT, " +
                    "price_per_copy DOUBLE, " +
                    "UNIQUE (title, publication_year))");

            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS book_authors (" +
                    "book_id BIGINT NOT NULL, " +
                    "author_id BIGINT NOT NULL, " +
                    "PRIMARY KEY (book_id, author_id), " +
                    "FOREIGN KEY (book_id) REFERENCES books(id), " +
                    "FOREIGN KEY (author_id) REFERENCES authors(id))");
        }
    }

    public void saveBook(Book book) throws SQLException {
        // Одна транзакція: або збережеться вся книга з авторами, або нічого
        try (Connection connection = DriverManager.getConnection(URL)) {
            connection.setAutoCommit(false);
            try {
                long bookId = saveAndGetBookId(connection, book);
                for (Author author : book.getAuthors()) {
                    long authorId = saveAndGetAuthorId(connection, author);
                    linkBookAndAuthor(connection, bookId, authorId);
                }
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            }
        }
    }

    private long saveAndGetBookId(Connection connection, Book book) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "MERGE INTO books (title, publication_year, page_count, copy_count, price_per_copy) " +
                "KEY (title, publication_year) VALUES (?, ?, ?, ?, ?)")) {
            statement.setString(1, book.getTitle());
            statement.setInt(2, book.getPublicationYear());
            statement.setInt(3, book.getPageCount());
            statement.setInt(4, book.getCopyCount());
            statement.setDouble(5, book.getPricePerCopy());
            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT id FROM books WHERE title = ? AND publication_year = ?")) {
            statement.setString(1, book.getTitle());
            statement.setInt(2, book.getPublicationYear());
            ResultSet result = statement.executeQuery();
            result.next();
            return result.getLong("id");
        }
    }

    private long saveAndGetAuthorId(Connection connection, Author author) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "MERGE INTO authors (full_name, birth_year) " +
                "KEY (full_name, birth_year) VALUES (?, ?)")) {
            statement.setString(1, author.getFullName());
            statement.setInt(2, author.getBirthYear());
            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT id FROM authors WHERE full_name = ? AND birth_year = ?")) {
            statement.setString(1, author.getFullName());
            statement.setInt(2, author.getBirthYear());
            ResultSet result = statement.executeQuery();
            result.next();
            return result.getLong("id");
        }
    }

    private void linkBookAndAuthor(Connection connection, long bookId, long authorId)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "MERGE INTO book_authors (book_id, author_id) KEY (book_id, author_id) VALUES (?, ?)")) {
            statement.setLong(1, bookId);
            statement.setLong(2, authorId);
            statement.executeUpdate();
        }
    }
}

