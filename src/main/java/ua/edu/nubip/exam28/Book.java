package ua.edu.nubip.exam28;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Book {
    private String title;
    private List<Author> authors;
    private int publicationYear;
    private int pageCount;
    private int copyCount;
    private double pricePerCopy;

    public Book() {
        this("Без назви", new ArrayList<>(), 0, 0, 0, 0.0);
    }

    public Book(String title, List<Author> authors, int publicationYear,
                int pageCount, int copyCount, double pricePerCopy) {
        this.title = title;
        // Робимо свою копію списку, щоб його не змінили випадково ззовні
        this.authors = new ArrayList<>(authors);
        this.publicationYear = publicationYear;
        this.pageCount = pageCount;
        this.copyCount = copyCount;
        this.pricePerCopy = pricePerCopy;
    }

    public void printInfo() {
        String authorNames = authors.stream()
                .map(Author::getFullName)
                .collect(Collectors.joining(", "));

        System.out.println("Назва: " + title);
        System.out.println("Автори: " + authorNames);
        System.out.println("Рік видання: " + publicationYear);
        System.out.println("Кількість сторінок: " + pageCount);
        System.out.println("Кількість примірників: " + copyCount);
        System.out.printf("Ціна одного примірника: %.2f грн%n", pricePerCopy);
    }

    public boolean hasAuthor(String fullName) {
        return authors.stream()
                .anyMatch(author -> author.getFullName().equalsIgnoreCase(fullName.trim()));
    }

    public double getTotalValue() {
        return copyCount * pricePerCopy;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Author> getAuthors() {
        return new ArrayList<>(authors);
    }

    public void setAuthors(List<Author> authors) {
        this.authors = new ArrayList<>(authors);
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getCopyCount() {
        return copyCount;
    }

    public void setCopyCount(int copyCount) {
        this.copyCount = copyCount;
    }

    public double getPricePerCopy() {
        return pricePerCopy;
    }

    public void setPricePerCopy(double pricePerCopy) {
        this.pricePerCopy = pricePerCopy;
    }
}
