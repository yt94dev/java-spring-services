package org.example.models;

public class Comment {
    private String author;
    private String commentText;

    public void addAuthor(String author) {
        this.author = author;
    }

    public void addText(String text) {
        this.commentText = text;
    }

    public String getAuthor() {
        return author;
    }

    public String getCommentText() {
        return commentText;
    }
}
