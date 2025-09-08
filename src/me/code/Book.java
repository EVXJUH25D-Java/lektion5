package me.code;

import java.util.Date;

public class Book {
    private String author;
    private Date releaseDate;

    // Getters
    public String getAuthor() {
        return this.author;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    // Setters
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
}
