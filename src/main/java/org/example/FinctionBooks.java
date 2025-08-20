package org.example;

public class FictionBook extends Books {
    private String genre;

    public FictionBook(String title, String author, String isbn, boolean available, String genre) {
        super(title, author, isbn, available);
        this.genre = genre;
    }

    public getTitle{
        return title;
    }

    public void displayBookInfo() {
        super.displayBookInfo();
        System.out.println("Genre: " + genre);
    }
}

