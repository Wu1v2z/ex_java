package ua.edu.nubip.exam28;

import java.util.Objects;

public class Author {
    private String fullName;
    private int birthYear;

    // Порожній конструктор теж потрібен за умовою білета
    public Author() {
        this("Невідомий автор", 0);
    }

    public Author(String fullName, int birthYear) {
        this.fullName = fullName;
        this.birthYear = birthYear;
    }

    public void printFullName() {
        System.out.println(fullName);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Author)) return false;
        Author author = (Author) object;
        return birthYear == author.birthYear && Objects.equals(fullName, author.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, birthYear);
    }

    @Override
    public String toString() {
        return fullName + " (рік народження: " + birthYear + ")";
    }
}

