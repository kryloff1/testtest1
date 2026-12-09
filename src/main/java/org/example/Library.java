package org.example;

public class Library {
    private String name;
    private Book[] books;
    private int bookCount;

    public Library(String name, int capacity) {
        this.name = name;
        this.books = new Book[capacity];

    }

    public boolean addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
            return true;
        }
        return false;


    }

    public void findByAuthor(String author) {
        for (int i = 0; i < bookCount; i++) {
            Book currentBook = books[i];
            if (currentBook.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(currentBook.getInfo());
            }

        }
    }

    public void printAvailable() {
        for (int i = 0; i < bookCount; i++) {
            Book currentBook = books[i];
            if (currentBook.isAvailable()) {
                System.out.println(currentBook.getInfo());
            }
        }
    }

    public String getStats() {
        int borrowCount = 0;
        int availableCount = 0;
        for (int i = 0; i < bookCount; i++) {
            Book currentBook = books[i];
            if (currentBook.isAvailable()) {
                availableCount++;
            } else {
                borrowCount++;

            }
        }

        return "Библиотека \"" + name + "\nВсего книг: " + bookCount + "\nДоступно: " + availableCount + "\nВыдано: " + borrowCount;
    }

    public Book getBestBook() {
        Book bestBook = books[0];
        for (int i = 1; i < bookCount; i++) {
            Book currentBook = books[i];
            if(currentBook.getRating() > bestBook.getRating()) {
                bestBook = currentBook;
            }
        }
        return bestBook;

    }


}


