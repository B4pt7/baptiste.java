package com.hesias.business;

public class Book {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof Book) && ((Book)obj).getTitle().equals(this.getTitle());
    }
}
