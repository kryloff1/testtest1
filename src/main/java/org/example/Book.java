package org.example;

public class Book {
    private String title;
    private String author;
    private int year;
    private boolean isAvailable;
    private int rating;


    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getRating() {
        return rating;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        }

    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean borrow() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        } else {
            return false;
        }
    }

    public void returnBook() {
        isAvailable = true;
    }

    public String getInfo() {
        String status;
        if (isAvailable) {
            status = " [Доступна]";
        } else {
            status = " [Выдана]";
        }
        return "\"" + title + "\"  - " + author + " (" + year + ")" + status;
    }

    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }
}


